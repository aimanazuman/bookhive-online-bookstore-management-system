package com.bookhive.model;

import java.math.BigDecimal;
import java.sql.Timestamp;

/**
 * Book - Model class representing a book in the bookstore.
 */
public class Book {

    private int bookId;
    private String title;
    private String author;
    private String isbn;
    private BigDecimal price;
    private int stockQty;
    private int categoryId;
    private String categoryName;   // Joined from categories table
    private String description;
    private String imageUrl;
    private Timestamp createdAt;
    private Timestamp updatedAt;

    // ── Constructors ──────────────────────────────────────────

    public Book() {}

    public Book(String title, String author, String isbn, BigDecimal price,
                int stockQty, int categoryId, String description) {
        this.title = title;
        this.author = author;
        this.isbn = isbn;
        this.price = price;
        this.stockQty = stockQty;
        this.categoryId = categoryId;
        this.description = description;
    }

    // ── Getters & Setters ─────────────────────────────────────

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getTitle() { return title; }
    public void setTitle(String title) { this.title = title; }

    public String getAuthor() { return author; }
    public void setAuthor(String author) { this.author = author; }

    public String getIsbn() { return isbn; }
    public void setIsbn(String isbn) { this.isbn = isbn; }

    public BigDecimal getPrice() { return price; }
    public void setPrice(BigDecimal price) { this.price = price; }

    public int getStockQty() { return stockQty; }
    public void setStockQty(int stockQty) { this.stockQty = stockQty; }

    public int getCategoryId() { return categoryId; }
    public void setCategoryId(int categoryId) { this.categoryId = categoryId; }

    public String getCategoryName() { return categoryName; }
    public void setCategoryName(String categoryName) { this.categoryName = categoryName; }

    public String getDescription() { return description; }
    public void setDescription(String description) { this.description = description; }

    public String getImageUrl() { return imageUrl; }
    public void setImageUrl(String imageUrl) { this.imageUrl = imageUrl; }

    public Timestamp getCreatedAt() { return createdAt; }
    public void setCreatedAt(Timestamp createdAt) { this.createdAt = createdAt; }

    public Timestamp getUpdatedAt() { return updatedAt; }
    public void setUpdatedAt(Timestamp updatedAt) { this.updatedAt = updatedAt; }

    @Override
    public String toString() {
        return "Book{bookId=" + bookId + ", title='" + title + "', author='" + author + "'}";
    }
}
