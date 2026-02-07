package com.simple_bank.src.modules.customer.Mapper;

import com.simple_bank.src.modules.customer.Customer;
import com.simple_bank.src.modules.customer.DTO.CustomerResponseDTO;

public class CustomerEntityToDTO {

    public CustomerEntityToDTO(){}

    public static CustomerResponseDTO toDTO(Customer customer){
        return new CustomerResponseDTO(customer.getId(), customer.getName(),customer.getEmail(),customer.getDocument(),customer.getRole());
    }

}
