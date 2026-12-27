package shop.user.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import shop.user.entity.User;

public interface UserRepository extends JpaRepository<User, Long> {}
