package com.projeto.ecommerce.dto;

import com.projeto.ecommerce.enums.StatusDoPedido;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class OrderEntityDto {
    private UUID id;

    private LocalDate moment;

    @NotNull(message = "Status is required")
    private StatusDoPedido status;

    @NotNull(message = "Client ID is required")
    private UUID clientId;

    private List<OrderItemDto> items = new ArrayList<>();
}