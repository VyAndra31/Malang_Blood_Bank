package services;

import model.entities.Hospital;
import model.entities.Order;
import model.entities.OrderItem;
import model.enums.OrderStatus;
import utilities.IdGenerator;
import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class OrderService {
    private List<Order> orders = new ArrayList<>();
    private BloodBankService bloodBankService;

    public OrderService(BloodBankService bloodBankService) {
        this.bloodBankService = bloodBankService;
    }

    public void addOrder(Hospital hospital, List<OrderItem> orderItems) {
        String id = IdGenerator.generateOrderId();
        Order order = new Order(id, hospital, orderItems, LocalDate.now());
        orders.add(order);
        System.out.println("✓ Order dari " + hospital.getName() + " berhasil dibuat dengan ID " + id);
        processOrder(order);
    }

    public void processOrder(Order order) {
        for (OrderItem item : order.getOrderItems()) {
            if (!bloodBankService.isStockAvailable(item.getBloodType(), item.getQuantity())) {
                order.setStatus(OrderStatus.REJECTED);
                System.out.println("✗ Order " + order.getId() + " REJECTED! Stok "
                        + item.getBloodType() + " tidak cukup.");
                return;
            }
        }
        for (OrderItem item : order.getOrderItems()) {
            bloodBankService.reduceStock(item.getBloodType(), item.getQuantity());
        }
        order.setStatus(OrderStatus.FULFILLED);
        System.out.println("✓ Order " + order.getId() + " FULFILLED!");
    }

    public List<Order> getAllOrders() {
        return orders;
    }

    public List<Order> getOrdersByStatus(OrderStatus status) {
        List<Order> result = new ArrayList<>();
        for (Order o : orders) {
            if (o.getStatus() == status) result.add(o);
        }
        return result;
    }
}