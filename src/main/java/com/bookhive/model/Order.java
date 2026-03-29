package com.bookhive.model;

import java.math.BigDecimal;
import java.sql.Timestamp;
import java.util.ArrayList;
import java.util.List;

/**
 * Order - Model class representing a customer order.
 */
public class Order {

    private int orderId;
    private int userId;
    private String customerName;       // Joined from users table
    private Timestamp orderDate;
    private BigDecimal totalAmount;
    private String status;             // PENDING, CONFIRMED, SHIPPED, DELIVERED, CANCELLED
    private String shippingAddress;
    private List<OrderItem> items;     // Order line items

    // ── Constructors ──────────────────────────────────────────

    public Order() {
        this.items = new ArrayList<>();
    }

    public Order(int userId, String shippingAddress) {
        this.userId = userId;
        this.shippingAddress = shippingAddress;
        this.totalAmount = BigDecimal.ZERO;
        this.status = "PENDING";
        this.items = new ArrayList<>();
    }

    // ── Getters & Setters ─────────────────────────────────────

    public int getOrderId() { return orderId; }
    public void setOrderId(int orderId) { this.orderId = orderId; }

    public int getUserId() { return userId; }
    public void setUserId(int userId) { this.userId = userId; }

    public String getCustomerName() { return customerName; }
    public void setCustomerName(String customerName) { this.customerName = customerName; }

    public Timestamp getOrderDate() { return orderDate; }
    public void setOrderDate(Timestamp orderDate) { this.orderDate = orderDate; }

    public BigDecimal getTotalAmount() { return totalAmount; }
    public void setTotalAmount(BigDecimal totalAmount) { this.totalAmount = totalAmount; }

    public String getStatus() { return status; }
    public void setStatus(String status) { this.status = status; }

    public String getShippingAddress() { return shippingAddress; }
    public void setShippingAddress(String shippingAddress) { this.shippingAddress = shippingAddress; }

    public List<OrderItem> getItems() { return items; }
    public void setItems(List<OrderItem> items) { this.items = items; }

    public void addItem(OrderItem item) { this.items.add(item); }

    /**
     * Calculate total from order items.
     */
    public BigDecimal calculateTotal() {
        BigDecimal total = BigDecimal.ZERO;
        for (OrderItem item : items) {
            total = total.add(item.getUnitPrice().multiply(BigDecimal.valueOf(item.getQuantity())));
        }
        this.totalAmount = total;
        return total;
    }

    @Override
    public String toString() {
        return "Order{orderId=" + orderId + ", status='" + status + "', total=" + totalAmount + "}";
    }
}
