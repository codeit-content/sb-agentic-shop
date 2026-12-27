package shop;

import org.junit.jupiter.api.Test;
import shop.common.exception.ShopException;
import shop.user.repository.UserRepository;
import shop.user.service.UserService;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.Mockito.*;

class UserServiceTest {
    @Test
    void unknownUserReportsDomainError() {
        UserRepository users = mock(UserRepository.class);
        UserService service = new UserService(users);
        ShopException error = assertThrows(ShopException.class, () -> service.get(99L));
        assertEquals("USER_NOT_FOUND", error.getMessage());
    }
}
