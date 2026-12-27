package shop.order.controller;

import org.springframework.web.bind.annotation.*;
import shop.order.dto.*;
import shop.order.service.OrderService;
import java.util.List;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/users/{userId}/orders")
public class OrderController {
    private final OrderService service;

    public OrderController(OrderService service) {
        this.service = service;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public OrderResponse place(@PathVariable Long userId) {
        return service.place(userId);
    }

    @PostMapping("/{orderId}/cancel")
    public OrderResponse cancel(@PathVariable Long userId, @PathVariable Long orderId) {
        return service.cancel(userId, orderId);
    }

    @GetMapping
    public List<OrderResponse> list(@PathVariable Long userId) {
        return service.list(userId);
    }

    @GetMapping("/{orderId}")
    public OrderResponse get(@PathVariable Long userId, @PathVariable Long orderId) {
        return service.get(userId, orderId);
    }
}
