package com.re.ss08.dto;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Positive;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@NoArgsConstructor
@AllArgsConstructor
public class RefundRequest {
    @NotBlank
    @Pattern(regexp = "^[A-Za-z0-9]+$", message = "transactionCode must be alphanumeric")
    private String transactionCode;

    @NotNull
    @Positive
    private Double amount;
}
