<%@ page contentType="text/html;charset=UTF-8" language="java" %>
<%@ taglib prefix="c" uri="http://java.sun.com/jsp/jstl/core" %>
<!DOCTYPE html>
<html lang="en">
<head>
    <meta charset="UTF-8">
    <meta name="viewport" content="width=device-width, initial-scale=1.0">
    <title>Place Order - BookHive</title>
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
        <h2>Place New Order</h2>

        <form method="post" action="${pageContext.request.contextPath}/orders" class="form-card">

            <div class="form-group">
                <label for="shippingAddress">Shipping Address *</label>
                <textarea id="shippingAddress" name="shippingAddress" rows="3" required
                          placeholder="Enter your full shipping address"></textarea>
            </div>

            <h3>Select Books</h3>
            <table class="data-table">
                <thead>
                    <tr>
                        <th>Select</th>
                        <th>Book Title</th>
                        <th>Author</th>
                        <th>Price (RM)</th>
                        <th>Stock</th>
                        <th>Quantity</th>
                        <th>Subtotal (RM)</th>
                    </tr>
                </thead>
                <tbody>
                    <c:forEach var="book" items="${books}">
                        <tr>
                            <td>
                                <input type="checkbox" class="book-check"
                                       data-price="${book.price}" data-row="${book.bookId}">
                                <input type="hidden" name="bookId" value="${book.bookId}" disabled
                                       class="book-id-${book.bookId}">
                            </td>
                            <td>${book.title}</td>
                            <td>${book.author}</td>
                            <td>${book.price}</td>
                            <td>${book.stockQty}</td>
                            <td>
                                <input type="number" name="quantity" value="1" min="1"
                                       max="${book.stockQty}" class="qty-input qty-${book.bookId}"
                                       data-price="${book.price}" data-row="${book.bookId}"
                                       disabled style="width: 70px;">
                            </td>
                            <td class="subtotal-${book.bookId}">RM 0.00</td>
                        </tr>
                    </c:forEach>
                </tbody>
                <tfoot>
                    <tr>
                        <td colspan="6" class="text-right"><strong>Grand Total:</strong></td>
                        <td><strong id="grandTotal">RM 0.00</strong></td>
                    </tr>
                </tfoot>
            </table>

            <div class="form-actions">
                <button type="submit" class="btn btn-primary">Place Order</button>
                <a href="${pageContext.request.contextPath}/orders" class="btn btn-secondary">Cancel</a>
            </div>
        </form>
    </div>

    <script>
        // Dynamic price calculation (client-side preview — actual calc done server-side)
        document.querySelectorAll('.book-check').forEach(function(cb) {
            cb.addEventListener('change', function() {
                var row = this.dataset.row;
                var qtyInput = document.querySelector('.qty-' + row);
                var hiddenInput = document.querySelector('.book-id-' + row);
                qtyInput.disabled = !this.checked;
                hiddenInput.disabled = !this.checked;
                if (!this.checked) {
                    qtyInput.value = 1;
                }
                calculateTotals();
            });
        });

        document.querySelectorAll('.qty-input').forEach(function(input) {
            input.addEventListener('input', calculateTotals);
        });

        function calculateTotals() {
            var grandTotal = 0;
            document.querySelectorAll('.book-check:checked').forEach(function(cb) {
                var row = cb.dataset.row;
                var price = parseFloat(cb.dataset.price);
                var qty = parseInt(document.querySelector('.qty-' + row).value) || 0;
                var subtotal = price * qty;
                document.querySelector('.subtotal-' + row).textContent = 'RM ' + subtotal.toFixed(2);
                grandTotal += subtotal;
            });
            // Clear unchecked subtotals
            document.querySelectorAll('.book-check:not(:checked)').forEach(function(cb) {
                document.querySelector('.subtotal-' + cb.dataset.row).textContent = 'RM 0.00';
            });
            document.getElementById('grandTotal').textContent = 'RM ' + grandTotal.toFixed(2);
        }
    </script>
</body>
</html>
