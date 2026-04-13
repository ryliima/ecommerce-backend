package com.projeto.ecommerce.controllers;

import com.projeto.ecommerce.dto.ProductEntityDto;
import com.projeto.ecommerce.entities.ProductEntity;
import com.projeto.ecommerce.services.product.ProductService;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/products")
public class ProductController {

    private final ProductService productService;

    public ProductController(ProductService productService) {
        this.productService = productService;
    }

    @PostMapping
    public ResponseEntity<ProductEntityDto> create(@RequestBody ProductEntityDto dto) {
        return ResponseEntity.ok(productService.create(dto));
    }

    @GetMapping
    public ResponseEntity<List<ProductEntity>> showAll() {
        return ResponseEntity.ok(productService.showall());
    }

    @GetMapping("/{id}")
    public ResponseEntity<ProductEntityDto> showOne(@PathVariable UUID id) {

        Optional<ProductEntityDto> product = productService.showone(id);
        if (product.isPresent()) {
            return ResponseEntity.ok(product.get());

            Optional<ProductEntityDto> found = productService.showone(id);
            if (found.isPresent()) {
                return ResponseEntity.ok(found.get());

            }
            return ResponseEntity.notFound().build();
        }

        @PutMapping("/{id}")
        public ResponseEntity<ProductEntityDto> update(@PathVariable UUID id, @RequestBody ProductEntityDto dto) {
            return ResponseEntity.ok(productService.update(id, dto));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable UUID id) {
            productService.delete(id);
            return ResponseEntity.noContent().build();
        }
    }