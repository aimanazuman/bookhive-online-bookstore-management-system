<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Books - BookHive</title>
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
        <div class="page-header">
            <h2>Book Catalogue</h2>
            <c:if test="${sessionScope.role == 'ADMIN'}">
                <a href="${pageContext.request.contextPath}/books?action=add" class="btn btn-primary">+ Add New Book</a>
            </c:if>
        </div>

        <!-- Flash Messages -->
        <c:if test="${not empty sessionScope.message}">
            <div class="alert alert-success">${sessionScope.message}</div>
            <c:remove var="message" scope="session"/>
        </c:if>
        <c:if test="${not empty sessionScope.error}">
            <div class="alert alert-error">${sessionScope.error}</div>
            <c:remove var="error" scope="session"/>
        </c:if>

        <!-- ═══ SEARCH BAR ═══ -->
        <div class="search-bar">
            <form method="get" action="${pageContext.request.contextPath}/books" class="search-form">
                <input type="text" name="search" placeholder="Search by title, author, or ISBN..."
                       value="${searchKeyword}" class="search-input">
                <button type="submit" class="btn btn-primary">Search</button>
                <c:if test="${not empty searchKeyword}">
                    <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Clear</a>
                </c:if>
            </form>

            <!-- Category Filter -->
            <form method="get" action="${pageContext.request.contextPath}/books" class="filter-form">
                <select name="category" onchange="this.form.submit()">
                    <option value="">All Categories</option>
                    <c:forEach var="cat" items="${categories}">
                        <option value="${cat.categoryId}"
                            ${selectedCategory == cat.categoryId ? 'selected' : ''}>
                            ${cat.categoryName}
                        </option>
                    </c:forEach>
                </select>
            </form>
        </div>

        <!-- ═══ BOOKS TABLE ═══ -->
        <c:if test="${not empty searchKeyword}">
            <p class="search-results">Showing results for "<strong>${searchKeyword}</strong>" (${books.size()} found)</p>
        </c:if>

        <table class="data-table">
            <thead>
                <tr>
                    <th>ID</th>
                    <th>Title</th>
                    <th>Author</th>
                    <th>ISBN</th>
                    <th>Category</th>
                    <th>Price (RM)</th>
                    <th>Stock</th>
                    <th>Actions</th>
                </tr>
            </thead>
            <tbody>
                <c:forEach var="book" items="${books}">
                    <tr>
                        <td>${book.bookId}</td>
                        <td><strong>${book.title}</strong></td>
                        <td>${book.author}</td>
                        <td>${book.isbn}</td>
                        <td>${book.categoryName}</td>
                        <td>${book.price}</td>
                        <td>
                            <span class="${book.stockQty < 5 ? 'text-danger' : 'text-success'}">
                                ${book.stockQty}
                            </span>
                        </td>
                        <td class="actions">
                            <a href="${pageContext.request.contextPath}/books?action=view&id=${book.bookId}"
                               class="btn btn-sm btn-info">View</a>
                            <c:if test="${sessionScope.role == 'ADMIN'}">
                                <a href="${pageContext.request.contextPath}/books?action=edit&id=${book.bookId}"
                                   class="btn btn-sm btn-warning">Edit</a>
                                <a href="${pageContext.request.contextPath}/books?action=delete&id=${book.bookId}"
                                   class="btn btn-sm btn-danger"
                                   onclick="return confirm('Are you sure you want to delete this book?')">Delete</a>
                            </c:if>
                        </td>
                    </tr>
                </c:forEach>
                <c:if test="${empty books}">
                    <tr><td colspan="8" class="text-center">No books found.</td></tr>
                </c:if>
            </tbody>
        </table>
    </div>
</body>
</html>
