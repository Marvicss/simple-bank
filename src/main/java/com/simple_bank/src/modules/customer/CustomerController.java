package com.simple_bank.src.modules.customer;


import com.simple_bank.src.modules.customer.DTO.CustomerResponseDTO;
import com.simple_bank.src.modules.customer.Mapper.CustomerEntityToDTO;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/customer")
public class CustomerController {

    private final CustomerService customerService;

    public CustomerController(CustomerService customerService){
        this.customerService = customerService;
    }


    @GetMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> findById(@PathVariable Long id){
        Customer customer =  customerService.findById(id);
        return ResponseEntity.ok(CustomerEntityToDTO.toDTO(customer));
    }

    @GetMapping("/")
    public ResponseEntity<List<CustomerResponseDTO>> findAll(){
        List<Customer> customers = customerService.findAll();
        List<CustomerResponseDTO> responses = customers.stream().map(CustomerEntityToDTO::toDTO).collect(Collectors.toList());
        return ResponseEntity.ok(responses);
    }

    @PostMapping("/")
    public ResponseEntity<CustomerResponseDTO> create(@RequestBody Customer customer){
        Customer createdCustomer = customerService.create(customer);
        return ResponseEntity.ok(CustomerEntityToDTO.toDTO(createdCustomer));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CustomerResponseDTO> update(@PathVariable Long id, @RequestBody Customer customer){
        Customer updatedCustomer = customerService.update(id, customer);
        return ResponseEntity.ok(CustomerEntityToDTO.toDTO(updatedCustomer));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> delete(@PathVariable Long id){
        boolean hasDeleted = customerService.delete(id);
        return ResponseEntity.ok(hasDeleted);
    }



}
