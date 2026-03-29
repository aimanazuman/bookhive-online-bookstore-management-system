<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Orders - BookHive</title>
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
        <div class="page-header">
            <h2>Orders</h2>
            <a href="${pageContext.request.contextPath}/orders?action=add" class="btn btn-primary">+ Place New Order</a>
        </div>

        <c:if test="${not empty sessionScope.message}">
            <div class="alert alert-success">${sessionScope.message}</div>
            <c:remove var="message" scope="session"/>
        </c:if>
        <c:if test="${not empty sessionScope.error}">
            <div class="alert alert-error">${sessionScope.error}</div>
            <c:remove var="error" scope="session"/>
        </c:if>

        <table class="data-table">
            <thead>
                <tr>
                    <th>Order ID</th>
                    <c:if test="${sessionScope.role == 'ADMIN'}">
                        <th>Customer</th>
                    </c:if>
                    <th>Date</th>
                    <th>Total (RM)</th>
                    <th>Status</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="order" items="${orders}">
                    <tr>
                        <td>#${order.orderId}</td>
                        <c:if test="${sessionScope.role == 'ADMIN'}">
                            <td>${order.customerName}</td>
                        </c:if>
                        <td>${order.orderDate}</td>
                        <td><strong>RM ${order.totalAmount}</strong></td>
                        <td><span class="badge badge-${order.status}">${order.status}</span></td>
                        <td class="actions">
                            <a href="${pageContext.request.contextPath}/orders?action=view&id=${order.orderId}"
                               class="btn btn-sm btn-info">View</a>
                            <c:if test="${sessionScope.role == 'ADMIN'}">
                                <!-- Update Status Dropdown -->
                                <select onchange="updateStatus(${order.orderId}, this.value)" class="status-select">
                                    <option value="">Change Status</option>
                                    <option value="PENDING">Pending</option>
                                    <option value="CONFIRMED">Confirmed</option>
                                    <option value="SHIPPED">Shipped</option>
                                    <option value="DELIVERED">Delivered</option>
                                    <option value="CANCELLED">Cancelled</option>
                                </select>
                                <a href="${pageContext.request.contextPath}/orders?action=delete&id=${order.orderId}"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Are you sure you want to delete this order?')">Delete</a>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty orders}">
                    <tr><td colspan="6" class="text-center">No orders found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>

    <script>
        function updateStatus(orderId, status) {
            if (status && confirm('Update order #' + orderId + ' to ' + status + '?')) {
                window.location.href = '${pageContext.request.contextPath}/orders?action=updateStatus&id='
                    + orderId + '&status=' + status;
            }
        }
    </script>
</body>
</html>
