package com.projeto.ecommerce.requests;

import com.projeto.ecommerce.entities.OrderEntity;
import lombok.Getter;
import lombok.Setter;

import java.time.LocalDate;

@Getter
@Setter
public class OrderDTO {

    public OrderDTO(OrderEntity order) {
        this.id = order.getId();
        this.moment(LocalDate.now());
    }
}
