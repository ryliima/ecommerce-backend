package com.projeto.ecommerce.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.time.LocalDate;
import java.util.UUID;

@Setter
@Getter
@NoArgsConstructor
@AllArgsConstructor
@Entity
public class PaymentEntity {

    @Id
    private UUID id;

    private LocalDate moment;

    @OneToOne
    @MapsId
    @JoinColumn(name = "order_id")
    private OrderEntity order;
}