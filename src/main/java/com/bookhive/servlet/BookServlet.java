package com.bookhive.servlet;

import com.bookhive.dao.*;
import com.bookhive.model.Book;
import com.bookhive.model.Category;

import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;
import java.io.IOException;
import java.math.BigDecimal;
import java.util.List;

/**
 * BookServlet - Handles all CRUD operations for books.
 *
 * URL Mappings:
 *   GET  /books              → List all books (with optional search)
 *   GET  /books?action=add   → Show add book form
 *   GET  /books?action=edit&id=X → Show edit form with pre-filled values
 *   POST /books?action=add   → Create new book
 *   POST /books?action=edit  → Update existing book
 *   GET  /books?action=delete&id=X → Delete book (with confirmation via JS)
 */
@WebServlet("/books")
public class BookServlet extends HttpServlet {

    private BookDAO bookDAO = new BookDAOImpl();
    private CategoryDAO categoryDAO = new CategoryDAOImpl();

    @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");
        if (action == null) action = "list";

        switch (action) {
            case "add":
                showAddForm(request, response);
                break;
            case "edit":
                showEditForm(request, response);
                break;
            case "delete":
                deleteBook(request, response);
                break;
            case "view":
                viewBook(request, response);
                break;
            default:
                listBooks(request, response);
                break;
        }
    }

    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        String action = request.getParameter("action");

        if ("add".equals(action)) {
            addBook(request, response);
        } else if ("edit".equals(action)) {
            updateBook(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/books");
        }
    }

    // ── LIST (with search) ────────────────────────────────────
    private void listBooks(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        String keyword = request.getParameter("search");
        String categoryFilter = request.getParameter("category");
        List<Book> books;

        if (keyword != null && !keyword.trim().isEmpty()) {
            books = bookDAO.searchBooks(keyword.trim());
            request.setAttribute("searchKeyword", keyword);
        } else if (categoryFilter != null && !categoryFilter.isEmpty()) {
            books = bookDAO.getBooksByCategory(Integer.parseInt(categoryFilter));
            request.setAttribute("selectedCategory", categoryFilter);
        } else {
            books = bookDAO.getAllBooks();
        }

        request.setAttribute("books", books);
        request.setAttribute("categories", categoryDAO.getAllCategories());
        request.getRequestDispatcher("/book-list.jsp").forward(request, response);
    }

    // ── ADD FORM ──────────────────────────────────────────────
    private void showAddForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        request.setAttribute("categories", categoryDAO.getAllCategories());
        request.getRequestDispatcher("/book-form.jsp").forward(request, response);
    }

    // ── ADD (Create) ──────────────────────────────────────────
    private void addBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {

        // Server-side validation
        String title = request.getParameter("title");
        String author = request.getParameter("author");
        String priceStr = request.getParameter("price");
        String stockStr = request.getParameter("stockQty");

        if (title == null || title.trim().isEmpty() ||
            author == null || author.trim().isEmpty() ||
            priceStr == null || stockStr == null) {
            request.setAttribute("error", "All required fields must be filled.");
            request.setAttribute("categories", categoryDAO.getAllCategories());
            request.getRequestDispatcher("/book-form.jsp").forward(request, response);
            return;
        }

        try {
            Book book = new Book();
            book.setTitle(title.trim());
            book.setAuthor(author.trim());
            book.setIsbn(request.getParameter("isbn"));
            book.setPrice(new BigDecimal(priceStr));
            book.setStockQty(Integer.parseInt(stockStr));
            book.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
            book.setDescription(request.getParameter("description"));
            book.setImageUrl(request.getParameter("imageUrl"));

            if (bookDAO.addBook(book)) {
                request.getSession().setAttribute("message", "Book added successfully!");
                response.sendRedirect(request.getContextPath() + "/books");
            } else {
                request.setAttribute("error", "Failed to add book.");
                request.setAttribute("categories", categoryDAO.getAllCategories());
                request.getRequestDispatcher("/book-form.jsp").forward(request, response);
            }
        } catch (NumberFormatException e) {
            request.setAttribute("error", "Invalid number format for price or stock.");
            request.setAttribute("categories", categoryDAO.getAllCategories());
            request.getRequestDispatcher("/book-form.jsp").forward(request, response);
        }
    }

    // ── EDIT FORM (pre-filled) ────────────────────────────────
    private void showEditForm(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int bookId = Integer.parseInt(request.getParameter("id"));
        Book book = bookDAO.getBookById(bookId);

        if (book != null) {
            request.setAttribute("book", book);
            request.setAttribute("categories", categoryDAO.getAllCategories());
            request.getRequestDispatcher("/book-form.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/books");
        }
    }

    // ── UPDATE ────────────────────────────────────────────────
    private void updateBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        try {
            Book book = new Book();
            book.setBookId(Integer.parseInt(request.getParameter("bookId")));
            book.setTitle(request.getParameter("title").trim());
            book.setAuthor(request.getParameter("author").trim());
            book.setIsbn(request.getParameter("isbn"));
            book.setPrice(new BigDecimal(request.getParameter("price")));
            book.setStockQty(Integer.parseInt(request.getParameter("stockQty")));
            book.setCategoryId(Integer.parseInt(request.getParameter("categoryId")));
            book.setDescription(request.getParameter("description"));
            book.setImageUrl(request.getParameter("imageUrl"));

            if (bookDAO.updateBook(book)) {
                request.getSession().setAttribute("message", "Book updated successfully!");
            } else {
                request.getSession().setAttribute("error", "Failed to update book.");
            }
        } catch (Exception e) {
            request.getSession().setAttribute("error", "Invalid input: " + e.getMessage());
        }
        response.sendRedirect(request.getContextPath() + "/books");
    }

    // ── DELETE ─────────────────────────────────────────────────
    private void deleteBook(HttpServletRequest request, HttpServletResponse response)
            throws IOException {
        int bookId = Integer.parseInt(request.getParameter("id"));
        if (bookDAO.deleteBook(bookId)) {
            request.getSession().setAttribute("message", "Book deleted successfully!");
        } else {
            request.getSession().setAttribute("error", "Failed to delete book.");
        }
        response.sendRedirect(request.getContextPath() + "/books");
    }

    // ── VIEW DETAIL ───────────────────────────────────────────
    private void viewBook(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        int bookId = Integer.parseInt(request.getParameter("id"));
        Book book = bookDAO.getBookById(bookId);
        if (book != null) {
            request.setAttribute("book", book);
            request.getRequestDispatcher("/book-detail.jsp").forward(request, response);
        } else {
            response.sendRedirect(request.getContextPath() + "/books");
        }
    }
}
