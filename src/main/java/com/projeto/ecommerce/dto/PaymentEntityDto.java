package com.projeto.ecommerce.dto;

import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class PaymentEntityDto implements Serializable {

    private UUID id;

    @NotNull
    private LocalDate moment;

    @NotNull
    private UUID orderId;
}