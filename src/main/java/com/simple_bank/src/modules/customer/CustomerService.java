package com.simple_bank.src.modules.customer;

import com.simple_bank.helper.DocumentValidateHelper;
import com.simple_bank.src.modules.customer.DTO.CustomerResponseDTO;
import jakarta.persistence.EntityNotFoundException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class CustomerService {

    private final CustomerRepository customerRepository;
    private final PasswordEncoder passwordEncoder;
    private final DocumentValidateHelper documentValidateHelper;

    public CustomerService(CustomerRepository customerRepository, PasswordEncoder passwordEncoder, DocumentValidateHelper documentValidateHelper) {
        this.customerRepository = customerRepository;
        this.passwordEncoder = passwordEncoder;
        this.documentValidateHelper = documentValidateHelper;
    }


    public Customer create(Customer customer){
        String hashPassword = passwordEncoder.encode(customer.getPassword());
        customer.setPassword(hashPassword);
        return customerRepository.save(customer);

    }

    public Customer findById(Long id) {

        return customerRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Customer not found"));


    }

    public Customer findByEmail(String email) throws Exception{
        boolean emailIsValid = email.matches("^[\\\\w.-]+@[\\\\w.-]+\\\\.\\\\w+$");
        if(!emailIsValid){
            throw new Exception("Email format is invalid");
        }

        return customerRepository.findByEmail(email);
    }

    public Customer findByDocument(String document) throws Exception {
        boolean documentIsValid = documentValidateHelper.validateCPF(document) || documentValidateHelper.validateCNPJ(document);

        if(!documentIsValid){
            throw new Exception("Document is invalid");
        }

        return customerRepository.findByDocument(document);
    }

    public List<Customer> findAll(){
        return customerRepository.findAll();

    }

    public Customer update(Long id, Customer customer){
        if(customerRepository.existsById(id)){
            customer.setId(id);
            String hashedPassword = passwordEncoder.encode(customer.getPassword());
            customer.setPassword(hashedPassword);
            return customerRepository.save(customer);
        }

        return null;

    }

    public boolean delete(Long id){
        if(customerRepository.existsById(id)){
            customerRepository.deleteById(id);
            return true;
        }
        return false;
    }
}
