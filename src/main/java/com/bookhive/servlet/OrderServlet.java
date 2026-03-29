package com.bookhive.servlet;

import com.bookhive.dao.*;
import com.bookhive.model.*;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * OrderServlet - Handles order CRUD operations.
 * Includes calculation feature: auto-calculates total price from items.
 */
@WebServlet("/orders")
public class OrderServlet extends HttpServlet {

    private OrderDAO orderDAO = new OrderDAOImpl();
    private BookDAO bookDAO = new BookDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String action = request.getParameter("action");
        if (action == null) action = "list";

        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        switch (action) {
            case "add":
                showAddForm(request, response);
                break;
            case "view":
                viewOrder(request, response);
                break;
            case "updateStatus":
                updateStatus(request, response);
                break;
            case "delete":
                deleteOrder(request, response);
                break;
            default:
                listOrders(request, response, user);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        createOrder(request, response);
    }

    // ── LIST ORDERS ───────────────────────────────────────────
    private void listOrders(HttpServletRequest request, HttpServletResponse response, User user)
            throws ServletException, IOException {
        List<Order> orders;
        if ("ADMIN".equals(user.getRole())) {
            orders = orderDAO.getAllOrders();
        } else {
            orders = orderDAO.getOrdersByUserId(user.getUserId());
        }
        request.setAttribute("orders", orders);
        request.getRequestDispatcher("/order-list.jsp").forward(request, response);
    }

    // ── ADD FORM ──────────────────────────────────────────────
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("books", bookDAO.getAllBooks());
        request.getRequestDispatcher("/order-form.jsp").forward(request, response);
    }

    // ── CREATE ORDER (with calculation) ───────────────────────
    private void createOrder(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        HttpSession session = request.getSession(false);
        User user = (User) session.getAttribute("user");

        String shippingAddress = request.getParameter("shippingAddress");
        String[] bookIds = request.getParameterValues("bookId");
        String[] quantities = request.getParameterValues("quantity");

        if (bookIds == null || bookIds.length == 0) {
            session.setAttribute("error", "Please select at least one book.");
            response.sendRedirect(request.getContextPath() + "/orders?action=add");
            return;
        }

        Order order = new Order(user.getUserId(), shippingAddress);

        // Build order items and CALCULATE totals
        BigDecimal grandTotal = BigDecimal.ZERO;
        for (int i = 0; i < bookIds.length; i++) {
            int bookId = Integer.parseInt(bookIds[i]);
            int qty = Integer.parseInt(quantities[i]);

            if (qty <= 0) continue;

            Book book = bookDAO.getBookById(bookId);
            if (book != null) {
                OrderItem item = new OrderItem(bookId, qty, book.getPrice());
                order.addItem(item);

                // Calculation: subtotal = unit_price * quantity
                BigDecimal subtotal = book.getPrice().multiply(BigDecimal.valueOf(qty));
                grandTotal = grandTotal.add(subtotal);
            }
        }

        // Set calculated total
        order.setTotalAmount(grandTotal);
        order.setStatus("PENDING");

        if (orderDAO.createOrder(order)) {
            session.setAttribute("message", "Order placed successfully! Total: RM " + grandTotal);
            response.sendRedirect(request.getContextPath() + "/orders");
        } else {
            session.setAttribute("error", "Failed to place order.");
            response.sendRedirect(request.getContextPath() + "/orders?action=add");
        }
    }

    // ── VIEW ORDER DETAIL ─────────────────────────────────────
    private void viewOrder(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int orderId = Integer.parseInt(request.getParameter("id"));
        Order order = orderDAO.getOrderById(orderId);
        if (order != null) {
            request.setAttribute("order", order);
            request.getRequestDispatcher("/order-detail.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/orders");
        }
    }

    // ── UPDATE STATUS (Admin) ─────────────────────────────────
    private void updateStatus(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int orderId = Integer.parseInt(request.getParameter("id"));
        String status = request.getParameter("status");
        orderDAO.updateOrderStatus(orderId, status);
        request.getSession().setAttribute("message", "Order status updated to " + status);
        response.sendRedirect(request.getContextPath() + "/orders");
    }

    // ── DELETE ORDER ──────────────────────────────────────────
    private void deleteOrder(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int orderId = Integer.parseInt(request.getParameter("id"));
        if (orderDAO.deleteOrder(orderId)) {
            request.getSession().setAttribute("message", "Order deleted successfully!");
        } else {
            request.getSession().setAttribute("error", "Failed to delete order.");
        }
        response.sendRedirect(request.getContextPath() + "/orders");
    }
}
