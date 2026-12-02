package com.example.accessing_data_jpa2.model;

import jakarta.persistence.*;

import java.util.ArrayList;
import java.util.List;
import lombok.Data;


@Data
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


}