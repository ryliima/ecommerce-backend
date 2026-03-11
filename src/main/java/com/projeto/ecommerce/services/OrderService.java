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
    private PaymentRepository paymentRepository;

    public OrderService(OrderRepository orderRepository,
                        PaymentRepository paymentRepository) {

        this.orderRepository = orderRepository;
        this.paymentRepository = paymentRepository;
    }

    public OrderDTO criarPedido(OrderDTO dto){

        OrderEntity order = new OrderEntity();

        order.setMoment(LocalDate.now());
        order.setStatus(StatusDoPedido.AWAITING_PAYMENT);

        // cria pagamento
        PaymentEntity paymentEntity = new PaymentEntity();
        paymentEntity.setOrder(order);

        // relaciona pedido com pagamento
        order.setPayment(paymentEntity);

        // salva pedido
        orderRepository.save(order);

        return new OrderDTO(order);
    }
}