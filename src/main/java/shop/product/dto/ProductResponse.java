package shop.product.dto;

import shop.product.entity.Product;

public record ProductResponse(Long id, String name, int price, int stock) {
    public static ProductResponse from(Product product) {
        return new ProductResponse(product.getId(), product.getName(), product.getPrice(), product.getStock());
    }
}
