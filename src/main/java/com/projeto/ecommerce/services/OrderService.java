package com.projeto.ecommerce.services;

import com.projeto.ecommerce.entities.OrderEntity;
import com.projeto.ecommerce.entities.PaymentEntity;
import com.projeto.ecommerce.enums.StatusDoPedido;
import com.projeto.ecommerce.repositories.OrderRepository;
import com.projeto.ecommerce.repositories.PaymentRepository;
import com.projeto.ecommerce.requests.OrderDTO;
import org.springframework.stereotype.Service;
import java.time.LocalDate;

@Service
public class OrderService {

    private OrderRepository orderRepository;

    public OrderService(OrderRepository orderRepository) {
        this.orderRepository = orderRepository;
    }

    public OrderDTO criarPedido(OrderDTO dto){

        OrderEntity order = new OrderEntity();
        order.setClient(client);
        order.setMoment(LocalDate.now());
        order.setStatus(StatusDoPedido.AWAITING_PAYMENT);
        PaymentEntity paymentEntity = new PaymentEntity();
        paymentEntity.setOrder(order);

        return new OrderDTO(order);
    }

}
