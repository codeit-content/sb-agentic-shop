package shop.cart.dto;

import shop.cart.entity.CartItem;

public record CartResponse(Long productId, int price, int quantity) {
    public static CartResponse from(CartItem item) {
        return new CartResponse(item.getProduct().getId(), item.getProduct().getPrice(), item.getQuantity());
    }
}
