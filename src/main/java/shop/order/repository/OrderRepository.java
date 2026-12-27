package shop.order.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import shop.order.entity.Order;
import java.util.List;

public interface OrderRepository extends JpaRepository<Order, Long> {
    List<Order> findByUserIdOrderByIdDesc(Long userId);
    java.util.Optional<Order> findByIdAndUserId(Long id, Long userId);
}
