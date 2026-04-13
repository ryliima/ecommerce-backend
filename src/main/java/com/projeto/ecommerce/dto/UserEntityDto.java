package com.projeto.ecommerce.dto;

import com.projeto.ecommerce.enums.Role;
import com.projeto.ecommerce.enums.RoleEnum;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.List;
import java.util.UUID;

@Getter
@AllArgsConstructor
@NoArgsConstructor
public class UserEntityDto implements Serializable {

    private UUID id;

    @NotNull
    @Size(min = 4, max = 20)
    private String name;

    @Email
    private String email;

    @NotNull
    private String phone;

    @NotNull
    @Size(message = "more than 6 digits", min = 6, max = 30)

            String password;
    Role roles;

    private String password;

    private RoleEnum roles;


    @NotNull
    private List<OrderEntityDto> orders;
}