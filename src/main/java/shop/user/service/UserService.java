package shop.user.service;

import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import shop.common.exception.ShopException;
import shop.user.dto.*;
import shop.user.entity.User;
import shop.user.repository.UserRepository;

@Service
@Transactional(readOnly = true)
public class UserService {
    private final UserRepository users;

    public UserService(UserRepository users) {
        this.users = users;
    }

    public User require(Long id) {
        return users.findById(id).orElseThrow(() -> ShopException.missing("USER_NOT_FOUND"));
    }

    public UserResponse get(Long id) {
        User user = require(id);
        return new UserResponse(user.getId(), user.getName());
    }
}
