package com.example.accessing_data_jpa2.service;

import com.example.accessing_data_jpa2.dto.CustomerDto;
import com.example.accessing_data_jpa2.mapper.CustomerMapper;
import com.example.accessing_data_jpa2.model.Customer;
import com.example.accessing_data_jpa2.repository.CustomerRepository;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.stereotype.Service;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;

@Service
public class CustomerService {
    private static final Logger log = LoggerFactory.getLogger(CustomerService.class);

    @Autowired
    private CustomerRepository customerRepository;

    @Autowired
    CustomerMapper customerMapper;

    public List<CustomerDto> getAllCustomers() {
        List<Customer> lc = customerRepository.findAll();
        return customerMapper.toDTO(lc);
        //return lc.stream()
        //        .map(c -> new CustomerDto(c.getFirstName(), c.getLastName(), c.getEmail(), null))
        //        .toList();
    }

    public CustomerDto getCustomerById(long id) {
        Customer c = customerRepository.findById(id);
        return customerMapper.toDTO(c);
        //return new CustomerDto(c.getFirstName(), c.getLastName(), c.getEmail(), c.getIncidents());
    }

    public List<CustomerDto> getCustomersByLastName(String lastName) {
        List<Customer> lc = customerRepository.findByLastName(lastName);
        return customerMapper.toDTO(lc);
        //return lc.stream()
        //        .map(c -> new CustomerDto(c.getFirstName(), c.getLastName(), c.getEmail(), c.getIncidents()))
        //        .toList();
    }

    public CustomerDto addCustomer(CustomerDto customerDto) {
        //Customer c = new Customer(customerDto.firstName(), customerDto.lastName(), customerDto.email());
        Customer c = customerMapper.toEntity(customerDto);
        Customer customer = customerRepository.save(c);
        //return new CustomerDto(customer.getFirstName(), customer.getLastName(), customer.getEmail(), customer.getIncidents());
        return customerMapper.toDTO(customer);
    }

    public CustomerDto updateCustomer(Long id, CustomerDto customerDto) {
        Customer c = customerRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND,
                        "Customer not found with id " + id)
        );
        c.setFirstName(customerDto.firstName());
        c.setLastName(customerDto.lastName());
        c.setEmail(customerDto.email());
        customerRepository.save(c);
        //return new CustomerDto(c.getFirstName(), c.getLastName(), c.getEmail(), c.getIncidents());
        return customerMapper.toDTO(c);
    }

    public void deleteCustomer(Long id) {
        Customer c = customerRepository.findById(id).orElseThrow(
                () -> new ResponseStatusException(
                        HttpStatus.NOT_FOUND, "Customer not found with id " + id)
        );
        log.info("Deleting customer with id {}", id);
        customerRepository.deleteById(id);
    }
}
