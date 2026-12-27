package shop.order.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.common.exception.ShopException;
import shop.order.dto.*;
import shop.order.entity.Order;
import shop.order.repository.OrderRepository;
import java.util.List;
import shop.user.service.UserService;

@Service
@Transactional(readOnly = true)
public class OrderService {
    private final OrderRepository orders;
    private final UserService users;

    public OrderService(OrderRepository orders, UserService users) {
        this.orders = orders;
        this.users = users;
    }

    public List<OrderResponse> list(Long userId) {
        users.require(userId);
        return orders.findByUserIdOrderByIdDesc(userId).stream().map(OrderResponse::from).toList();
    }

    public OrderResponse get(Long userId, Long orderId) {
        return OrderResponse.from(require(userId, orderId));
    }

    private Order require(Long userId, Long orderId) {
        return orders.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> ShopException.missing("ORDER_NOT_FOUND"));
    }
}
