package ug.scoops;

import java.math.BigDecimal;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

enum OrderStatus { NEW, PAID, CANCELLED }
record Order(String id, OrderStatus status, BigDecimal total) { }

public class OrdersMain {
    public static void main(String[] args) {
        List<Order> orders = List.of(
                new Order("O1", OrderStatus.PAID, new BigDecimal("12000")),
                new Order("O2", OrderStatus.NEW, new BigDecimal("5000")),
                new Order("O3", OrderStatus.PAID, new BigDecimal("8500")),
                new Order("O4", OrderStatus.CANCELLED, new BigDecimal("3000")),
                new Order("O5", OrderStatus.PAID, new BigDecimal("4500"))
        );

        BigDecimal paidTotal = orders.stream()
                .filter(order -> order.status() == OrderStatus.PAID)
                .map(Order::total)
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        System.out.println("Paid total: " + paidTotal);

        Map<OrderStatus, Long> byStatus = orders.stream()
                .collect(Collectors.groupingBy(Order::status, Collectors.counting()));

        System.out.println("Orders by status: " + byStatus);
    }
}