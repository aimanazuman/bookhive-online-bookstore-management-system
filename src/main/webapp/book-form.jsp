<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>${not empty book ? 'Edit' : 'Add'} Book - BookHive</title>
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
        <h2>${not empty book ? 'Edit Book' : 'Add New Book'}</h2>

        <c:if test="${not empty error}">
            <div class="alert alert-error">${error}</div>
        </c:if>

        <!-- Book Form (used for both Add and Edit) -->
        <form method="post" action="${pageContext.request.contextPath}/books" class="form-card">
            <input type="hidden" name="action" value="${not empty book ? 'edit' : 'add'}">
            <c:if test="${not empty book}">
                <input type="hidden" name="bookId" value="${book.bookId}">
            </c:if>

            <div class="form-row">
                <div class="form-group">
                    <label for="title">Book Title *</label>
                    <input type="text" id="title" name="title" required
                           value="${book.title}" placeholder="Enter book title">
                </div>
                <div class="form-group">
                    <label for="author">Author *</label>
                    <input type="text" id="author" name="author" required
                           value="${book.author}" placeholder="Enter author name">
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="isbn">ISBN</label>
                    <input type="text" id="isbn" name="isbn"
                           value="${book.isbn}" placeholder="e.g. 978-0123456789">
                </div>
                <div class="form-group">
                    <label for="categoryId">Category *</label>
                    <select id="categoryId" name="categoryId" required>
                        <option value="">-- Select Category --</option>
                        <c:forEach var="cat" items="${categories}">
                            <option value="${cat.categoryId}"
                                ${book.categoryId == cat.categoryId ? 'selected' : ''}>
                                ${cat.categoryName}
                            </option>
                        </c:forEach>
                    </select>
                </div>
            </div>

            <div class="form-row">
                <div class="form-group">
                    <label for="price">Price (RM) *</label>
                    <input type="number" id="price" name="price" step="0.01" min="0" required
                           value="${book.price}" placeholder="0.00">
                </div>
                <div class="form-group">
                    <label for="stockQty">Stock Quantity *</label>
                    <input type="number" id="stockQty" name="stockQty" min="0" required
                           value="${book.stockQty}" placeholder="0">
                </div>
            </div>

            <div class="form-group">
                <label for="imageUrl">Image URL</label>
                <input type="text" id="imageUrl" name="imageUrl"
                       value="${book.imageUrl}" placeholder="https://example.com/image.jpg">
            </div>

            <div class="form-group">
                <label for="description">Description</label>
                <textarea id="description" name="description" rows="4"
                          placeholder="Enter book description">${book.description}</textarea>
            </div>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">
                    ${not empty book ? 'Update Book' : 'Add Book'}
                </button>
                <a href="${pageContext.request.contextPath}/books" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>
</body>
</html>
