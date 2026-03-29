package com.bookhive.dao;

import com.bookhive.model.Order;
import com.bookhive.model.OrderItem;
import java.util.List;

/**
 * OrderDAO - Interface defining data access operations for Order entity.
 */
public interface OrderDAO {

    /** Create a new order with its items. */
    boolean createOrder(Order order);

    /** Retrieve an order by ID (with items). */
    Order getOrderById(int orderId);

    /** Retrieve all orders. */
    List<Order> getAllOrders();

    /** Retrieve orders by user. */
    List<Order> getOrdersByUserId(int userId);

    /** Update order status. */
    boolean updateOrderStatus(int orderId, String status);

    /** Delete an order. */
    boolean deleteOrder(int orderId);

    /** Get order items for a specific order. */
    List<OrderItem> getOrderItems(int orderId);

    /** Calculate total revenue across all confirmed orders. */
    double getTotalRevenue();

    /** Get total number of orders. */
    int getTotalOrderCount();
}
