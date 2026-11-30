package com.example.accessing_data_jpa2.repository;

import com.example.accessing_data_jpa2.model.Incident;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface IncidentRepository extends JpaRepository<Incident, Long> {
}
