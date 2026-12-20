/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.lostfound.servlet;

import com.lostfound.dao.ItemDAO;
import com.lostfound.model.Item;
import com.lostfound.model.User;
import com.lostfound.util.AppLogger;
import com.lostfound.util.Validator;

import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.*;
import java.io.IOException;
import java.sql.SQLException;
import java.time.LocalDate;
/**
 *
 * @author siyan
 */

@WebServlet("/items")
public class ItemServlet extends HttpServlet {
    private final ItemDAO dao = new ItemDAO();

    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = Validator.t(req.getParameter("action"));
        try {
            switch (action) {
                case "add": {
                    Item item = new Item();
                    item.setDateReported(LocalDate.now().toString());
                    req.setAttribute("item", item);
                    req.setAttribute("formTitle", "Report an Item");
                    req.getRequestDispatcher("/WEB-INF/jsp/itemForm.jsp").forward(req, resp);
                    break;
                }
                case "edit": {
                    Item item = dao.getById(parseId(req.getParameter("id")));
                    if (item == null) {
                        flash(req, "Item not found.");
                        resp.sendRedirect(req.getContextPath() + "/items");
                        return;
                    }
                    req.setAttribute("item", item);
                    req.setAttribute("formTitle", "Update Item");
                    req.getRequestDispatcher("/WEB-INF/jsp/itemForm.jsp").forward(req, resp);
                    break;
                }
                case "search": {
                    String name = Validator.t(req.getParameter("name"));
                    String location = Validator.t(req.getParameter("location"));
                    req.setAttribute("items", dao.search(name, location));
                    req.setAttribute("searchName", name);
                    req.setAttribute("searchLocation", location);
                    req.getRequestDispatcher("/WEB-INF/jsp/items.jsp").forward(req, resp);
                    break;
                }
                default:
                    req.setAttribute("items", dao.getAll());
                    req.getRequestDispatcher("/WEB-INF/jsp/items.jsp").forward(req, resp);
            }
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {
        String action = Validator.t(req.getParameter("action"));
        User user = (User) req.getSession().getAttribute("user");
        try {
            switch (action) {
                case "save":
                    save(req, resp, user);
                    return;
                case "claim": {
                    Item item = dao.getById(parseId(req.getParameter("id")));
                    if (item != null && dao.markClaimed(item.getItemId())) {
                        AppLogger.log(user.getEmail(), "MARKED AS CLAIMED", item.getItemName());
                        flash(req, "Item marked as claimed.");
                    } else {
                        flash(req, "Could not mark the item as claimed.");
                    }
                    break;
                }
                case "delete": {
                    Item item = dao.getById(parseId(req.getParameter("id")));
                    if (item != null && dao.delete(item.getItemId())) {
                        AppLogger.log(user.getEmail(), "DELETED ITEM", item.getItemName());
                        flash(req, "Item deleted.");
                    } else {
                        flash(req, "Could not delete the item.");
                    }
                    break;
                }
                default:
                    break;
            }
            resp.sendRedirect(req.getContextPath() + "/items");
        } catch (SQLException e) {
            throw new ServletException(e);
        }
    }

    private void save(HttpServletRequest req, HttpServletResponse resp, User user)
            throws SQLException, ServletException, IOException {
        int id = parseId(req.getParameter("itemId"));

        Item item = new Item();
        item.setItemId(id);
        item.setUserId(user.getUserId());
        item.setItemName(Validator.t(req.getParameter("itemName")));
        item.setItemType(Validator.t(req.getParameter("itemType")));
        item.setDescription(Validator.t(req.getParameter("description")));
        item.setLocation(Validator.t(req.getParameter("location")));
        item.setDateReported(Validator.t(req.getParameter("dateReported")));
        item.setReportType(Validator.t(req.getParameter("reportType")));

        String error = null;
        if (item.getItemName().isEmpty() || item.getItemType().isEmpty() || item.getLocation().isEmpty()
                || item.getDateReported().isEmpty() || item.getReportType().isEmpty()) {
            error = "Item name, type, location, date and report type are required.";
        } else if (!Validator.validDate(item.getDateReported())) {
            error = "Please enter a valid date.";
        } else if (!item.getReportType().equals("Lost") && !item.getReportType().equals("Found")) {
            error = "Report type must be Lost or Found.";
        }

        if (error != null) {
            req.setAttribute("error", error);
            req.setAttribute("item", item);
            req.setAttribute("formTitle", id > 0 ? "Update Item" : "Report an Item");
            req.getRequestDispatcher("/WEB-INF/jsp/itemForm.jsp").forward(req, resp);
            return;
        }

        if (id > 0) {
            dao.update(item);
            AppLogger.log(user.getEmail(), "UPDATED ITEM", item.getItemName());
            flash(req, "Item updated successfully.");
        } else {
            dao.add(item); // status is set to Unclaimed by the DAO
            AppLogger.log(user.getEmail(), "ADDED ITEM", item.getItemName());
            flash(req, "Item reported successfully.");
        }
        resp.sendRedirect(req.getContextPath() + "/items");
    }

    private int parseId(String s) {
        try { return Integer.parseInt(Validator.t(s)); } catch (NumberFormatException e) { return 0; }
    }

    private void flash(HttpServletRequest req, String msg) {
        req.getSession().setAttribute("flash", msg);
    }
}
