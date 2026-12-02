package com.example.accessing_data_jpa2.model;

import jakarta.persistence.*;
import lombok.Data;

import java.time.LocalDateTime;

@Data
@Entity
@Table(name = "incidents")
public class Incident {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    @Column(nullable = false)
    private String titol;
    @Column()
    private String descripcio;
    @Column(name = "data_obertura", nullable = false)
    private LocalDateTime dataObertura = LocalDateTime.now();
    @Column(nullable = false)
    private String estat; // Ex: "OBERT", "TANCAT", "EN_PROGRES"

    @ManyToOne(fetch = FetchType.LAZY) // LAZY és gairebé sempre millor
    @JoinColumn(name = "customer_id") // Aquesta serà la COLUMNA de la clau forana
    private Customer customer;


    public Incident() {
    }

    public Incident(String titol, String descripcio, String estat) {
        this.titol = titol;
        this.descripcio = descripcio;
        this.estat = estat;
    }

}
