package com.simple_bank.src.modules.customer.DTO;

import com.simple_bank.enumerate.CustomerRoleEnum;

public record CustomerRequestDTO(
        String name,
        String email,
        String document,
        CustomerRoleEnum role,
        String password
) {
}
