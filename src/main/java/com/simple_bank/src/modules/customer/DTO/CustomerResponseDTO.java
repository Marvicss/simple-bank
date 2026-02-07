package com.simple_bank.src.modules.customer.DTO;

import com.simple_bank.enumerate.CustomerRoleEnum;

public record CustomerResponseDTO(
        Long id,
        String name,
        String email,
        String document,
        CustomerRoleEnum role
) {
}
