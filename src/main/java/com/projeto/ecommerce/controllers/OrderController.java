package com.projeto.ecommerce.controllers;

import com.projeto.ecommerce.dto.OrderEntityDto;
import com.projeto.ecommerce.entities.OrderEntity;
import com.projeto.ecommerce.services.order.OrderService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/orders")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping
    public ResponseEntity<OrderEntity> insert(@RequestBody OrderEntity obj) {
        return ResponseEntity.ok(orderService.insertItems(obj));
    }

    @GetMapping
    public ResponseEntity<List<OrderEntityDto>> showAll() {
        return ResponseEntity.ok(orderService.showall());
    }

    @GetMapping("/{id}")
    public ResponseEntity<OrderEntityDto> showOne(@PathVariable UUID id) {
        Optional<OrderEntity> found = orderService.showone(id);
        if (found.isPresent()) {
            return ResponseEntity.ok(orderService.toDto(found.get()));
        }
        return ResponseEntity.notFound().build();
    }

    @PutMapping("/{id}")
    public ResponseEntity<OrderEntityDto> update(@PathVariable UUID id, @RequestBody OrderEntityDto dto) {
        return ResponseEntity.ok(orderService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> delete(@PathVariable UUID id) {
        orderService.delete(id);
        return ResponseEntity.noContent().build();
    }
}