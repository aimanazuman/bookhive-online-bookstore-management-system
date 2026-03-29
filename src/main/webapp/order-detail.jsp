<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Order #${order.orderId} - BookHive</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="nav-brand">BookHive</div>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/books">Books</a>
            <a href="${pageContext.request.contextPath}/orders" class="active">Orders</a>
            <span class="nav-user">Welcome, ${sessionScope.username}</span>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">Logout</a>
        </div>
    </nav>

    <div class="container">
        <h2>Order #${order.orderId}</h2>

        <div class="order-detail-card">
            <table class="detail-table">
                <tr><th>Order ID</th><td>#${order.orderId}</td></tr>
                <tr><th>Customer</th><td>${order.customerName}</td></tr>
                <tr><th>Date</th><td>${order.orderDate}</td></tr>
                <tr><th>Status</th><td><span class="badge badge-${order.status}">${order.status}</span></td></tr>
                <tr><th>Shipping Address</th><td>${order.shippingAddress}</td></tr>
            </table>

            <h3>Order Items</h3>
            <table class="data-table">
                <thead>
                    <tr>
                        <th>#</th>
                        <th>Book Title</th>
                        <th>Unit Price (RM)</th>
                        <th>Quantity</th>
                        <th>Subtotal (RM)</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="item" items="${order.items}" varStatus="loop">
                        <tr>
                            <td>${loop.count}</td>
                            <td>${item.bookTitle}</td>
                            <td>${item.unitPrice}</td>
                            <td>${item.quantity}</td>
                            <td>${item.subtotal}</td>
                        </tr>
                    </c:forEach>
                </tbody>
                <tfoot>
                    <tr>
                        <td colspan="4" class="text-right"><strong>Grand Total:</strong></td>
                        <td><strong>RM ${order.totalAmount}</strong></td>
                    </tr>
                </tfoot>
            </table>

            <div class="form-actions">
                <a href="${pageContext.request.contextPath}/orders" class="btn btn-secondary">Back to Orders</a>
            </div>
        </div>
    </div>
</body>
</html>
