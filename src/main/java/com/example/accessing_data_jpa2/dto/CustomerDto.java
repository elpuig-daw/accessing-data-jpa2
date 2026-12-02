package com.example.accessing_data_jpa2.dto;

import java.util.List;

public record CustomerDto(
        String firstName,
        String lastName,
        String email,
        List<IncidentDto> incidents)
{

}
