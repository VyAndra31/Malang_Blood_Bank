package model.entities;

import model.enums.OrderStatus;
import java.time.LocalDate;
import java.util.List;

public class Order {
    private String id;
    private Hospital hospital;
    private List<OrderItem> orderItems;
    private LocalDate orderDate;
    private OrderStatus status;

    public Order(String id, Hospital hospital, List<OrderItem> orderItems, LocalDate orderDate) {
        this.id = id;
        this.hospital = hospital;
        this.orderItems = orderItems;
        this.orderDate = orderDate;
        this.status = OrderStatus.PENDING;
    }

    public String getId() { return id; }
    public Hospital getHospital() { return hospital; }
    public List<OrderItem> getOrderItems() { return orderItems; }
    public LocalDate getOrderDate() { return orderDate; }
    public OrderStatus getStatus() { return status; }
    public void setStatus(OrderStatus status) { this.status = status; }
}