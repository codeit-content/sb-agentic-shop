package shop.product.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import shop.product.entity.Product;

public interface ProductRepository extends JpaRepository<Product, Long> {}
