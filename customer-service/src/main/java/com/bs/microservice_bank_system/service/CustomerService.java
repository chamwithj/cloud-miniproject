package com.bs.microservice_bank_system.service;

import com.bs.microservice_bank_system.dto.CustomerRequestDTO;
import com.bs.microservice_bank_system.dto.CustomerResponseDTO;
import com.bs.microservice_bank_system.mapper.CustomerMapper;
import com.bs.microservice_bank_system.model.Customer;
import com.bs.microservice_bank_system.repository.CustomerRepository;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.UUID;

@Service
public class CustomerService {
    private CustomerRepository customerRepository;

    public CustomerService(CustomerRepository customerRepository){
        this.customerRepository = customerRepository;
    }

    public List<CustomerResponseDTO> getCustomers(){
        List<Customer> customers = customerRepository.findAll();

        return customers.stream()
                .map(CustomerMapper::toDTO).toList();
    }

    public CustomerResponseDTO createCustomer(CustomerRequestDTO customerRequestDTO){
        Customer newCustomer = customerRepository.save(CustomerMapper.toModel(customerRequestDTO));

        return CustomerMapper.toDTO(newCustomer);
    }


    public void deleteCustomer(UUID id){
        customerRepository.deleteById(id);
    }

}
