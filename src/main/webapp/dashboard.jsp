<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Dashboard - BookHive</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <!-- Navigation Bar -->
    <nav class="navbar">
        <div class="nav-brand">BookHive</div>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/dashboard" class="active">Dashboard</a>
            <a href="${pageContext.request.contextPath}/books">Books</a>
            <a href="${pageContext.request.contextPath}/orders">Orders</a>
            <span class="nav-user">Welcome, ${sessionScope.username} (${sessionScope.role})</span>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">Logout</a>
        </div>
    </nav>

    <div class="container">
        <h2>Dashboard</h2>

        <!-- Flash Messages -->
        <c:if test="${not empty sessionScope.message}">
            <div class="alert alert-success">${sessionScope.message}</div>
            <c:remove var="message" scope="session"/>
        </c:if>

        <!-- ═══ ADMIN DASHBOARD ═══ -->
        <c:if test="${sessionScope.role == 'ADMIN'}">
            <div class="stats-grid">
                <div class="stat-card stat-blue">
                    <div class="stat-number">${totalBooks}</div>
                    <div class="stat-label">Total Books</div>
                </div>
                <div class="stat-card stat-green">
                    <div class="stat-number">${totalOrders}</div>
                    <div class="stat-label">Total Orders</div>
                </div>
                <div class="stat-card stat-orange">
                    <div class="stat-number">RM ${totalRevenue}</div>
                    <div class="stat-label">Total Revenue</div>
                </div>
                <div class="stat-card stat-purple">
                    <div class="stat-number">RM ${inventoryValue}</div>
                    <div class="stat-label">Inventory Value</div>
                </div>
            </div>

            <h3>Recent Orders</h3>
            <table class="data-table">
                <thead>
                    <tr>
                        <th>Order ID</th>
                        <th>Customer</th>
                        <th>Date</th>
                        <th>Total (RM)</th>
                        <th>Status</th>
                        <th>Action</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="order" items="${recentOrders}">
                        <tr>
                            <td>#${order.orderId}</td>
                            <td>${order.customerName}</td>
                            <td>${order.orderDate}</td>
                            <td>${order.totalAmount}</td>
                            <td><span class="badge badge-${order.status}">${order.status}</span></td>
                            <td>
                                <a href="${pageContext.request.contextPath}/orders?action=view&id=${order.orderId}"
                                   class="btn btn-sm btn-info">View</a>
                            </td>
                        </tr>
                    </c:forEach>
                </tbody>
            </table>
        </c:if>

        <!-- ═══ CUSTOMER DASHBOARD ═══ -->
        <c:if test="${sessionScope.role == 'CUSTOMER'}">
            <div class="stats-grid">
                <div class="stat-card stat-blue">
                    <div class="stat-number">${bookCount}</div>
                    <div class="stat-label">Books Available</div>
                </div>
                <div class="stat-card stat-green">
                    <div class="stat-number">${myOrders.size()}</div>
                    <div class="stat-label">My Orders</div>
                </div>
            </div>

            <div class="quick-actions">
                <a href="${pageContext.request.contextPath}/books" class="btn btn-primary">Browse Books</a>
                <a href="${pageContext.request.contextPath}/orders?action=add" class="btn btn-success">Place New Order</a>
            </div>

            <c:if test="${not empty myOrders}">
                <h3>My Recent Orders</h3>
                <table class="data-table">
                    <thead>
                        <tr>
                            <th>Order ID</th>
                            <th>Date</th>
                            <th>Total (RM)</th>
                            <th>Status</th>
                        </tr>
                    </thead>
                    <tbody>
                        <c:forEach var="order" items="${myOrders}">
                            <tr>
                                <td>#${order.orderId}</td>
                                <td>${order.orderDate}</td>
                                <td>${order.totalAmount}</td>
                                <td><span class="badge badge-${order.status}">${order.status}</span></td>
                            </tr>
                        </c:forEach>
                    </tbody>
                </table>
            </c:if>
        </c:if>
    </div>
</body>
</html>
