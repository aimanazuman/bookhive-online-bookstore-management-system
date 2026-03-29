package com.bookhive.dao;

import com.bookhive.model.Book;
import com.bookhive.util.DBConnection;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

/**
 * BookDAOImpl - Implements BookDAO interface using JDBC.
 * Handles all database operations for the books table.
 */
public class BookDAOImpl implements BookDAO {

    // ── CREATE ────────────────────────────────────────────────
    @Override
    public boolean addBook(Book book) {
        String sql = "INSERT INTO books (title, author, isbn, price, stock_qty, category_id, description, image_url) "
                   + "VALUES (?, ?, ?, ?, ?, ?, ?, ?)";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getIsbn());
            ps.setBigDecimal(4, book.getPrice());
            ps.setInt(5, book.getStockQty());
            ps.setInt(6, book.getCategoryId());
            ps.setString(7, book.getDescription());
            ps.setString(8, book.getImageUrl());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ── RETRIEVE (Single) ─────────────────────────────────────
    @Override
    public Book getBookById(int bookId) {
        String sql = "SELECT b.*, c.category_name FROM books b "
                   + "LEFT JOIN categories c ON b.category_id = c.category_id "
                   + "WHERE b.book_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            ResultSet rs = ps.executeQuery();
            if (rs.next()) {
                return mapResultSetToBook(rs);
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return null;
    }

    // ── RETRIEVE (All) ────────────────────────────────────────
    @Override
    public List<Book> getAllBooks() {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.*, c.category_name FROM books b "
                   + "LEFT JOIN categories c ON b.category_id = c.category_id "
                   + "ORDER BY b.title ASC";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            while (rs.next()) {
                books.add(mapResultSetToBook(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    // ── UPDATE ────────────────────────────────────────────────
    @Override
    public boolean updateBook(Book book) {
        String sql = "UPDATE books SET title=?, author=?, isbn=?, price=?, stock_qty=?, "
                   + "category_id=?, description=?, image_url=? WHERE book_id=?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setString(1, book.getTitle());
            ps.setString(2, book.getAuthor());
            ps.setString(3, book.getIsbn());
            ps.setBigDecimal(4, book.getPrice());
            ps.setInt(5, book.getStockQty());
            ps.setInt(6, book.getCategoryId());
            ps.setString(7, book.getDescription());
            ps.setString(8, book.getImageUrl());
            ps.setInt(9, book.getBookId());
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ── DELETE ─────────────────────────────────────────────────
    @Override
    public boolean deleteBook(int bookId) {
        String sql = "DELETE FROM books WHERE book_id = ?";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, bookId);
            return ps.executeUpdate() > 0;
        } catch (SQLException e) {
            e.printStackTrace();
            return false;
        }
    }

    // ── SEARCH ────────────────────────────────────────────────
    @Override
    public List<Book> searchBooks(String keyword) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.*, c.category_name FROM books b "
                   + "LEFT JOIN categories c ON b.category_id = c.category_id "
                   + "WHERE b.title LIKE ? OR b.author LIKE ? OR b.isbn LIKE ? "
                   + "ORDER BY b.title ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            String pattern = "%" + keyword + "%";
            ps.setString(1, pattern);
            ps.setString(2, pattern);
            ps.setString(3, pattern);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                books.add(mapResultSetToBook(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    // ── BY CATEGORY ───────────────────────────────────────────
    @Override
    public List<Book> getBooksByCategory(int categoryId) {
        List<Book> books = new ArrayList<>();
        String sql = "SELECT b.*, c.category_name FROM books b "
                   + "LEFT JOIN categories c ON b.category_id = c.category_id "
                   + "WHERE b.category_id = ? ORDER BY b.title ASC";
        try (Connection conn = DBConnection.getConnection();
             PreparedStatement ps = conn.prepareStatement(sql)) {
            ps.setInt(1, categoryId);
            ResultSet rs = ps.executeQuery();
            while (rs.next()) {
                books.add(mapResultSetToBook(rs));
            }
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return books;
    }

    // ── CALCULATIONS ──────────────────────────────────────────
    @Override
    public int getTotalBookCount() {
        String sql = "SELECT COUNT(*) FROM books";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getInt(1);
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0;
    }

    @Override
    public double getTotalInventoryValue() {
        String sql = "SELECT SUM(price * stock_qty) AS total_value FROM books";
        try (Connection conn = DBConnection.getConnection();
             Statement stmt = conn.createStatement();
             ResultSet rs = stmt.executeQuery(sql)) {
            if (rs.next()) return rs.getDouble("total_value");
        } catch (SQLException e) {
            e.printStackTrace();
        }
        return 0.0;
    }

    // ── Helper: Map ResultSet to Book ─────────────────────────
    private Book mapResultSetToBook(ResultSet rs) throws SQLException {
        Book book = new Book();
        book.setBookId(rs.getInt("book_id"));
        book.setTitle(rs.getString("title"));
        book.setAuthor(rs.getString("author"));
        book.setIsbn(rs.getString("isbn"));
        book.setPrice(rs.getBigDecimal("price"));
        book.setStockQty(rs.getInt("stock_qty"));
        book.setCategoryId(rs.getInt("category_id"));
        book.setCategoryName(rs.getString("category_name"));
        book.setDescription(rs.getString("description"));
        book.setImageUrl(rs.getString("image_url"));
        book.setCreatedAt(rs.getTimestamp("created_at"));
        book.setUpdatedAt(rs.getTimestamp("updated_at"));
        return book;
    }
}
