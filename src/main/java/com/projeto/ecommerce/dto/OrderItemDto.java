package com.projeto.ecommerce.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.UUID;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class OrderItemDto {

    @NotNull(message = "Product ID is required")
    private UUID productId;

    private String productName;

    @Min(value = 1, message = "Quantity must be at least 1")
    private int quantity;

    @Min(value = 0, message = "Price must be positive")
    private Double unitPrice;

    public Double getSubTotal() {
        if (this.unitPrice == null) return 0.0;
        return this.quantity * this.unitPrice;
    }
}