package com.example.accessing_data_jpa2.service;

import com.example.accessing_data_jpa2.dto.IncidentDto;
import com.example.accessing_data_jpa2.model.Incident;
import com.example.accessing_data_jpa2.repository.IncidentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class IncidentService {
    @Autowired
    private IncidentRepository incidentRepository;

    public List<IncidentDto> getAllIncidents() {
        List<Incident> li = incidentRepository.findAll();
        return li.stream()
                .map(i -> new IncidentDto(
                        i.getTitol(),
                        i.getDescripcio(),
                        i.getEstat(),
                        i.getDataObertura().toString()))
                .toList();
    }
}
