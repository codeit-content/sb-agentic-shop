package shop.product.dto;

import jakarta.validation.constraints.*;

public record ProductRequest(
        @NotBlank @Size(max = 80) String name,
        @NotNull @Positive Integer price,
        @NotNull @PositiveOrZero Integer stock) {}
