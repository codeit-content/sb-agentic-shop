package shop.common.exception;

import org.springframework.http.HttpStatus;

public class ShopException extends RuntimeException {
    private final HttpStatus status;

    public ShopException(HttpStatus status, String code) {
        super(code);
        this.status = status;
    }

    public HttpStatus getStatus() { return status; }

    public static ShopException missing(String code) {
        return new ShopException(HttpStatus.NOT_FOUND, code);
    }
}
