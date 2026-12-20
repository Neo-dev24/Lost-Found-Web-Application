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

@WebServlet("/register")
public class RegisterServlet extends HttpServlet {
    private final UserDAO dao = new UserDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.sendRedirect(req.getContextPath() + "/register.jsp");
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String name = Validator.t(req.getParameter("fullName"));
        String email = Validator.t(req.getParameter("email"));
        String password = Validator.t(req.getParameter("password"));
        String contact = Validator.t(req.getParameter("contactNumber"));

        String error = null;
        if (name.isEmpty() || email.isEmpty() || password.isEmpty() || contact.isEmpty()) {
            error = "All fields are required.";
        } else if (!Validator.validEmail(email)) {
            error = "Please enter a valid email address.";
        } else if (password.length() < 6) {
            error = "Password must be at least 6 characters.";
        } else if (!Validator.validPhone(contact)) {
            error = "Contact number must be 7 to 15 digits.";
        }

        try {
            if (error == null && dao.emailExists(email, 0)) {
                error = "That email address is already registered.";
            }
            if (error != null) {
                req.setAttribute("error", error);
                req.setAttribute("fullName", name);
                req.setAttribute("email", email);
                req.setAttribute("contactNumber", contact);
                req.getRequestDispatcher("/register.jsp").forward(req, resp);
                return;
            }
            User u = new User();
            u.setFullName(name);
            u.setEmail(email);
            u.setPassword(password);
            u.setContactNumber(contact);
            dao.register(u);
            req.setAttribute("success", "Registration successful. Please log in.");
            req.getRequestDispatcher("/login.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
