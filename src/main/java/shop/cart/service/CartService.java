package shop.cart.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.common.exception.ShopException;
import shop.cart.dto.*;
import shop.cart.entity.CartItem;
import shop.cart.repository.CartItemRepository;
import java.util.List;
import shop.user.service.UserService;
import shop.product.service.ProductService;
import org.springframework.http.HttpStatus;

@Service
@Transactional(readOnly = true)
public class CartService {
    private final CartItemRepository items;
    private final UserService users;
    private final ProductService products;

    public CartService(CartItemRepository items, UserService users, ProductService products) {
        this.items = items;
        this.users = users;
        this.products = products;
    }

    public List<CartResponse> list(Long userId) {
        users.require(userId);
        return items.findByUserIdOrderById(userId).stream().map(CartResponse::from).toList();
    }

    @Transactional
    public CartResponse add(Long userId, Long productId, int quantity) {
        if (items.findByUserIdAndProductId(userId, productId).isPresent()) {
            throw new ShopException(HttpStatus.CONFLICT, "ALREADY_IN_CART");
        }
        CartItem item = new CartItem(users.require(userId), products.require(productId), quantity);
        return CartResponse.from(items.save(item));
    }

    @Transactional
    public CartResponse update(Long userId, Long productId, int quantity) {
        CartItem item = require(userId, productId);
        item.changeQuantity(quantity);
        return CartResponse.from(item);
    }

    @Transactional
    public void remove(Long userId, Long productId) {
        items.delete(require(userId, productId));
    }

    private CartItem require(Long userId, Long productId) {
        return items.findByUserIdAndProductId(userId, productId)
                .orElseThrow(() -> ShopException.missing("CART_ITEM_NOT_FOUND"));
    }
}
