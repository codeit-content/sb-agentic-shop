package shop.cart.dto;

import jakarta.validation.constraints.*;

public record CartRequest(@NotNull @Min(1) @Max(999) Integer quantity) {}
