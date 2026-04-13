package com.projeto.ecommerce.controllers;

import com.projeto.ecommerce.dto.PaymentEntityDto;
import com.projeto.ecommerce.services.payment.PaymentService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/payments")
@RequiredArgsConstructor
public class PaymentController {

    private final PaymentService paymentService;

    @PostMapping("/orders/{orderId}")
    public ResponseEntity<PaymentEntityDto> create(@PathVariable UUID orderId, @RequestBody PaymentEntityDto dto) {
        return ResponseEntity.ok(paymentService.create(orderId, dto));
    }

    @GetMapping
    public ResponseEntity<List<PaymentEntityDto>> showAll() {
        return ResponseEntity.ok(paymentService.showall());
    }

    @GetMapping("/orders/{orderId}")
    public ResponseEntity<PaymentEntityDto> showOne(@PathVariable UUID orderId) {
        return ResponseEntity.ok(paymentService.showone(orderId));
    }

    @DeleteMapping("/orders/{orderId}")
    public ResponseEntity<Void> delete(@PathVariable UUID orderId) {
        paymentService.delete(orderId);
        return ResponseEntity.noContent().build();
    }
}