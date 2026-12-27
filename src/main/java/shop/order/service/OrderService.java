package shop.order.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.common.exception.ShopException;
import shop.order.dto.*;
import shop.order.entity.Order;
import shop.order.repository.OrderRepository;
import java.util.List;
import org.springframework.http.HttpStatus;
import shop.cart.entity.CartItem;
import shop.cart.repository.CartItemRepository;
import shop.order.entity.OrderItem;
import shop.user.service.UserService;

@Service
@Transactional(readOnly = true)
public class OrderService {
    private final OrderRepository orders;
    private final UserService users;

    private final CartItemRepository cart;

    public OrderService(OrderRepository orders, UserService users, CartItemRepository cart) {
        this.cart = cart;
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

    @Transactional
    public OrderResponse place(Long userId) {
        var user = users.require(userId);
        List<CartItem> items = cart.findByUserIdOrderById(userId);
        if (items.isEmpty()) {
            throw new ShopException(HttpStatus.CONFLICT, "EMPTY_CART");
        }
        List<OrderItem> lines = items.stream().map(item -> {
            var product = item.getProduct();
            product.decreaseStock(item.getQuantity());
            return new OrderItem(product, item.getQuantity());
        }).toList();
        Order order = orders.save(new Order(user, lines));
        cart.deleteAll(items);
        return OrderResponse.from(order);
    }

    @Transactional
    public OrderResponse cancel(Long userId, Long orderId) {
        Order order = require(userId, orderId);
        order.cancel();
        return OrderResponse.from(order);
    }

    private Order require(Long userId, Long orderId) {
        return orders.findByIdAndUserId(orderId, userId)
                .orElseThrow(() -> ShopException.missing("ORDER_NOT_FOUND"));
    }
}
