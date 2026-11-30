package com.example.accessing_data_jpa2.dto;

import com.example.accessing_data_jpa2.model.Incident;

import java.util.List;

public record CustomerDto(
        String firstName,
        String lastName,
        String email,
        List<Incident> incidents)
{

}
