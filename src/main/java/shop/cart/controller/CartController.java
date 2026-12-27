package shop.cart.controller;

import org.springframework.web.bind.annotation.*;
import shop.cart.dto.*;
import shop.cart.service.CartService;
import java.util.List;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;

@RestController
@RequestMapping("/users/{userId}/cart")
public class CartController {
    private final CartService service;

    public CartController(CartService service) {
        this.service = service;
    }

    @GetMapping
    public List<CartResponse> list(@PathVariable Long userId) {
        return service.list(userId);
    }

    @PostMapping("/{productId}")
    @ResponseStatus(HttpStatus.CREATED)
    public CartResponse add(@PathVariable Long userId, @PathVariable Long productId,
                            @Valid @RequestBody CartRequest request) {
        return service.add(userId, productId, request.quantity());
    }

    @PutMapping("/{productId}")
    public CartResponse update(@PathVariable Long userId, @PathVariable Long productId,
                               @Valid @RequestBody CartRequest request) {
        return service.update(userId, productId, request.quantity());
    }

    @DeleteMapping("/{productId}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void remove(@PathVariable Long userId, @PathVariable Long productId) {
        service.remove(userId, productId);
    }
}
