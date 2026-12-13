package com.bs.microservice_bank_system.mapper;

import com.bs.microservice_bank_system.dto.CustomerRequestDTO;
import com.bs.microservice_bank_system.dto.CustomerResponseDTO;
import com.bs.microservice_bank_system.model.Customer;

import java.time.LocalDate;

public class CustomerMapper {
    public static CustomerResponseDTO toDTO(Customer customer){
        CustomerResponseDTO customerResponseDTO = new CustomerResponseDTO();
        customerResponseDTO.setId(customer.getId().toString());
        customerResponseDTO.setName(customer.getName());
        customerResponseDTO.setEmail(customer.getEmail());
        customerResponseDTO.setAddress(customer.getAddress());
        customerResponseDTO.setRegisteredDate(customer.getRegisteredDate().toString());

        return customerResponseDTO;
    }

    public static Customer toModel(CustomerRequestDTO customerRequestDTO){
        Customer customer = new Customer();
        customer.setName(customerRequestDTO.getName());
        customer.setAddress(customerRequestDTO.getAddress());
        customer.setEmail(customerRequestDTO.getEmail());
        customer.setRegisteredDate(LocalDate.parse(customerRequestDTO.getRegisteredDate()));

        return customer;
    }
}
