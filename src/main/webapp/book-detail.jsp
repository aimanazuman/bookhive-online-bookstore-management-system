<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${book.title} - BookHive</title>
    <link rel="stylesheet" href="${pageContext.request.contextPath}/css/style.css">
</head>
<body>
    <nav class="navbar">
        <div class="nav-brand">BookHive</div>
        <div class="nav-links">
            <a href="${pageContext.request.contextPath}/dashboard">Dashboard</a>
            <a href="${pageContext.request.contextPath}/books" class="active">Books</a>
            <a href="${pageContext.request.contextPath}/orders">Orders</a>
            <span class="nav-user">Welcome, ${sessionScope.username}</span>
            <a href="${pageContext.request.contextPath}/logout" class="btn btn-logout">Logout</a>
        </div>
    </nav>

    <div class="container">
        <div class="book-detail">
            <div class="book-info">
                <h2>${book.title}</h2>
                <p class="book-author">by ${book.author}</p>

                <table class="detail-table">
                    <tr><th>ISBN</th><td>${book.isbn}</td></tr>
                    <tr><th>Category</th><td>${book.categoryName}</td></tr>
                    <tr><th>Price</th><td class="price">RM ${book.price}</td></tr>
                    <tr><th>Stock</th><td>${book.stockQty} units</td></tr>
                    <tr><th>Added</th><td>${book.createdAt}</td></tr>
                </table>

                <c:if test="${not empty book.description}">
                    <h3>Description</h3>
                    <p>${book.description}</p>
                </c:if>

                <div class="form-actions">
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Back to List</a>
                    <c:if test="${sessionScope.role == 'ADMIN'}">
                        <a href="${pageContext.request.contextPath}/books?action=edit&id=${book.bookId}"
                           class="btn btn-warning">Edit</a>
                    </c:if>
                </div>
            </div>
        </div>
    </div>
</body>
</html>
