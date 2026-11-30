package com.example.accessing_data_jpa2.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "customers")
public class    Customer {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;
    @Column(name = "first_name", nullable = false, length = 100) // Columna no nul·la
    private String firstName;

    @Column(name = "last_name", nullable = false, length = 100) // Columna no nul·la
    private String lastName;

    @Column(unique = true)
    private String email;

    @OneToMany(
            mappedBy = "customer", // "customer" és el NOM DEL CAMP a la classe Incidencia
            cascade = CascadeType.ALL, // Si esborro un client, esborra les seves incidències
            orphanRemoval = true, // Si trec una incidència de la llista, s'esborra
            fetch = FetchType.LAZY // No carreguis les incidències fins que no les demani
    )
    private List<Incident> incidents = new ArrayList<>();

    protected Customer() {}

    public Customer(String firstName, String lastName, String email) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
    }

    @Override
    public String toString() {
        return String.format(
                "Customer[id=%d, firstName='%s', lastName='%s']",
                id, firstName, lastName);
    }

    public List<Incident> getIncidents() {
        return incidents;
    }

    public Long getId() {
        return id;
    }

    public String getFirstName() {
        return firstName;
    }

    public String getEmail() {
        return email;
    }

    public void setEmail(String email) {
        this.email = email;
    }

    public String getLastName() {
        return lastName;
    }

    public void setFirstName(String firstName) {
        this.firstName = firstName;
    }

    public void setLastName(String lastName) {
        this.lastName = lastName;
    }
}