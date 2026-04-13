package com.projeto.ecommerce.dto;

import jakarta.validation.constraints.NotNull;
import lombok.Value;

import java.io.Serializable;
import java.util.UUID;

@Value
public class CategoryEntityDto implements Serializable {
    UUID id;

    @NotNull
    String name;
}