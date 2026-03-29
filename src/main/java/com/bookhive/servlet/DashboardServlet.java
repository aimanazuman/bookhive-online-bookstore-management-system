package com.bookhive.servlet;

import com.bookhive.dao.*;
import com.bookhive.model.User;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;

/**
 * DashboardServlet - Displays dashboard with statistics and calculations.
 * Admin sees: total books, total orders, revenue, inventory value.
 * Customer sees: their orders and browse books.
 */
@WebServlet("/dashboard")
public class DashboardServlet extends HttpServlet {

    private BookDAO bookDAO = new BookDAOImpl();
    private OrderDAO orderDAO = new OrderDAOImpl();
    private UserDAO userDAO = new UserDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        if ("ADMIN".equals(user.getRole())) {
            // Admin Dashboard — show statistics (Calculation Feature)
            request.setAttribute("totalBooks", bookDAO.getTotalBookCount());
            request.setAttribute("totalOrders", orderDAO.getTotalOrderCount());
            request.setAttribute("totalRevenue", String.format("%.2f", orderDAO.getTotalRevenue()));
            request.setAttribute("inventoryValue", String.format("%.2f", bookDAO.getTotalInventoryValue()));
            request.setAttribute("totalUsers", userDAO.getAllUsers().size());
            request.setAttribute("recentOrders", orderDAO.getAllOrders());
        } else {
            // Customer Dashboard
            request.setAttribute("myOrders", orderDAO.getOrdersByUserId(user.getUserId()));
            request.setAttribute("bookCount", bookDAO.getTotalBookCount());
        }

        request.getRequestDispatcher("/dashboard.jsp").forward(request, response);
    }
}
