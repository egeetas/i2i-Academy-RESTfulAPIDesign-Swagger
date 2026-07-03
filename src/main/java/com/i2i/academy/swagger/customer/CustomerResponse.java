package com.i2i.academy.swagger.customer;

import io.swagger.v3.oas.annotations.media.Schema;

@Schema(description = "Customer response")
public record CustomerResponse(
        @Schema(example = "1") Long id,
        @Schema(example = "Ada") String firstName,
        @Schema(example = "Lovelace") String lastName,
        @Schema(example = "ada.lovelace@example.com") String email,
        @Schema(example = "+90 555 123 45 67") String phone
) {
}
