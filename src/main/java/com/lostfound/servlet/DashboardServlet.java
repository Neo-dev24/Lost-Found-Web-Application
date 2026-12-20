/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lostfound.servlet;

import com.lostfound.dao.ItemDAO;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;


/**
 *
 * @author siyan
 */

@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {
    private final ItemDAO dao = new ItemDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        try {
            req.setAttribute("totalItems", dao.count(null));
            req.setAttribute("unclaimedItems", dao.count("Unclaimed"));
            req.setAttribute("claimedItems", dao.count("Claimed"));
            req.getRequestDispatcher("/WEB-INF/jsp/dashboard.jsp").forward(req, resp);
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }
}
