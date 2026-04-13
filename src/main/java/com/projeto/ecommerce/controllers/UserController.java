package com.projeto.ecommerce.controllers;

import com.projeto.ecommerce.dto.UserEntityDto;
import com.projeto.ecommerce.entities.UserEntity;
import com.projeto.ecommerce.services.user.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

@RestController
@RequestMapping("/users")
@RequiredArgsConstructor
public class UserController {

    private final UserService userService;

    @PostMapping("/user")
    public ResponseEntity<UserEntityDto> create(@RequestBody UserEntityDto dto) {
        return ResponseEntity.ok(userService.create(dto));
    }

    @GetMapping("/admin")
    public ResponseEntity<List<UserEntity>> showAll() {
        return ResponseEntity.ok(userService.showall());
    }

    @GetMapping("/{id}")
    public ResponseEntity<UserEntityDto> showOne(@PathVariable UUID id) {

        Optional<UserEntityDto> user = userService.showone(id);
        if (user.isPresent()) {
            return ResponseEntity.ok(user.get());

            Optional<UserEntityDto> found = userService.showone(id);
            if (found.isPresent()) {
                return ResponseEntity.ok(found.get());

            }
            return ResponseEntity.notFound().build();
        }

        @PutMapping("/{id}")
        public ResponseEntity<UserEntityDto> update(@PathVariable UUID id, @RequestBody UserEntityDto dto) {
            return ResponseEntity.ok(userService.update(id, dto));
        }

        @DeleteMapping("/{id}")
        public ResponseEntity<Void> delete(@PathVariable UUID id) {
            userService.delete(id);
            return ResponseEntity.noContent().build();
        }
    }