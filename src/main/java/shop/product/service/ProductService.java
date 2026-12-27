package shop.product.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.common.exception.ShopException;
import shop.product.dto.*;
import shop.product.entity.Product;
import shop.product.repository.ProductRepository;
import java.util.List;

@Service
@Transactional(readOnly = true)
public class ProductService {
    private final ProductRepository products;

    public ProductService(ProductRepository products) {
        this.products = products;
    }

    public Product require(Long id) {
        return products.findById(id).orElseThrow(() -> ShopException.missing("PRODUCT_NOT_FOUND"));
    }

    public List<ProductResponse> list() {
        return products.findAll().stream().map(ProductResponse::from).toList();
    }

    public ProductResponse get(Long id) {
        return ProductResponse.from(require(id));
    }

    @Transactional
    public ProductResponse create(ProductRequest request) {
        Product product = new Product(request.name(), request.price(), request.stock());
        return ProductResponse.from(products.save(product));
    }

    @Transactional
    public ProductResponse update(Long id, ProductRequest request) {
        Product product = require(id);
        product.update(request.name(), request.price(), request.stock());
        return ProductResponse.from(product);
    }
}
