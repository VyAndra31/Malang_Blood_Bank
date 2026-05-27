package controllers;

import model.entities.Hospital;
import model.entities.Order;
import model.entities.OrderItem;
import model.enums.OrderStatus;
import services.OrderService;
import java.util.List;

public class OrderController {
    private OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    public void addOrder(Hospital hospital, List<OrderItem> orderItems) {
        orderService.addOrder(hospital, orderItems);
    }

    public List<Order> getAllOrders() {
        return orderService.getAllOrders();
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        return orderService.getOrdersByStatus(status);
    }
}