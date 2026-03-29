package com.bookhive.model;

import java.math.BigDecimal;

/**
 * OrderItem - Model class representing a line item within an order.
 */
public class OrderItem {

    private int itemId;
    private int orderId;
    private int bookId;
    private String bookTitle;      // Joined from books table
    private int quantity;
    private BigDecimal unitPrice;
    private BigDecimal subtotal;

    // ── Constructors ──────────────────────────────────────────

    public OrderItem() {}

    public OrderItem(int bookId, int quantity, BigDecimal unitPrice) {
        this.bookId = bookId;
        this.quantity = quantity;
        this.unitPrice = unitPrice;
        this.subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
    }

    // ── Getters & Setters ─────────────────────────────────────

    public int getItemId() { return itemId; }
    public void setItemId(int itemId) { this.itemId = itemId; }

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getBookId() { return bookId; }
    public void setBookId(int bookId) { this.bookId = bookId; }

    public String getBookTitle() { return bookTitle; }
    public void setBookTitle(String bookTitle) { this.bookTitle = bookTitle; }

    public int getQuantity() { return quantity; }
    public void setQuantity(int quantity) { this.quantity = quantity; }

    public BigDecimal getUnitPrice() { return unitPrice; }
    public void setUnitPrice(BigDecimal unitPrice) { this.unitPrice = unitPrice; }

    public BigDecimal getSubtotal() { return subtotal; }
    public void setSubtotal(BigDecimal subtotal) { this.subtotal = subtotal; }

    /**
     * Calculate the subtotal (quantity * unit price).
     */
    public BigDecimal calculateSubtotal() {
        this.subtotal = unitPrice.multiply(BigDecimal.valueOf(quantity));
        return this.subtotal;
    }

    @Override
    public String toString() {
        return "OrderItem{itemId=" + itemId + ", bookId=" + bookId + ", qty=" + quantity + ", subtotal=" + subtotal + "}";
    }
}
