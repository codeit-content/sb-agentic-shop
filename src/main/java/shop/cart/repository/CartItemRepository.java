package shop.cart.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import shop.cart.entity.CartItem;
import java.util.List;

public interface CartItemRepository extends JpaRepository<CartItem, Long> {
    List<CartItem> findByUserIdOrderById(Long userId);
    java.util.Optional<CartItem> findByUserIdAndProductId(Long userId, Long productId);
}
