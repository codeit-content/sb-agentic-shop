package shop.order.dto;

import shop.order.entity.Order;
import java.util.List;

public record OrderResponse(Long id, Order.Status status, long totalPrice, List<Line> items) {
    public record Line(Long productId, int unitPrice, int quantity) {}

    public static OrderResponse from(Order order) {
        List<Line> items = order.getItems().stream()
                .map(item -> new Line(item.getProduct().getId(), item.getUnitPrice(), item.getQuantity()))
                .toList();
        return new OrderResponse(order.getId(), order.getStatus(), order.totalPrice(), items);
    }
}
