package com.example.accessing_data_jpa2.mapper;


import com.example.accessing_data_jpa2.dto.CustomerDto;
import com.example.accessing_data_jpa2.dto.IncidentDto;
import com.example.accessing_data_jpa2.model.Customer;
import com.example.accessing_data_jpa2.model.Incident;
import org.mapstruct.Mapper;

import java.util.List;

@Mapper(componentModel = "spring")
public interface CustomerMapper {
    CustomerDto toDTO(Customer customer);
    Customer toEntity(CustomerDto customerDTO);
    List<CustomerDto> toDTO(List<Customer> customers);
    List<IncidentDto> toIncidentDTO(List<Incident> incidents);
}
