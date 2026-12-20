/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lostfound.servlet;

import com.lostfound.dao.UserDAO;
import com.lostfound.model.User;
import com.lostfound.util.Validator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;

/**
 *
 * @author siyan
 */

@WebServlet("/profile")
public class ProfileServlet extends HttpServlet {
    private final UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        req.getRequestDispatcher("/WEB-INF/jsp/profile.jsp").forward(req, resp);
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        HttpSession session = req.getSession();
        User current = (User) session.getAttribute("user");

        String name = Validator.t(req.getParameter("fullName"));
        String email = Validator.t(req.getParameter("email"));
        String contact = Validator.t(req.getParameter("contactNumber"));
        String newPassword = Validator.t(req.getParameter("password"));

        String error = null;
        if (name.isEmpty() || email.isEmpty() || contact.isEmpty()) {
            error = "Name, email and contact number are required.";
        } else if (!Validator.validEmail(email)) {
            error = "Please enter a valid email address.";
        } else if (!Validator.validPhone(contact)) {
            error = "Contact number must be 7 to 15 digits.";
        } else if (!newPassword.isEmpty() && newPassword.length() < 6) {
            error = "New password must be at least 6 characters.";
        }

        try {
            if (error == null && dao.emailExists(email, current.getUserId())) {
                error = "That email address is already used by another account.";
            }
            if (error != null) {
                req.setAttribute("error", error);
                req.getRequestDispatcher("/WEB-INF/jsp/profile.jsp").forward(req, resp);
                return;
            }
            User updated = new User();
            updated.setUserId(current.getUserId());
            updated.setFullName(name);
            updated.setEmail(email);
            updated.setContactNumber(contact);
            dao.update(updated, newPassword);

            current.setFullName(name);
            current.setEmail(email);
            current.setContactNumber(contact);
            session.setAttribute("user", current);
            req.setAttribute("success", "Profile updated successfully.");
            req.getRequestDispatcher("/WEB-INF/jsp/profile.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
