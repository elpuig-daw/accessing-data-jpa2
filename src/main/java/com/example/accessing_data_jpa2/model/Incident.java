package com.example.accessing_data_jpa2.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;

@Entity
@Table(name = "incidents")
public class Incident {
    @Id
    @GeneratedValue(strategy= GenerationType.IDENTITY)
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


    public Incident() {}

    public Incident(String titol, String descripcio, String estat) {
        this.titol = titol;
        this.descripcio = descripcio;
        this.estat = estat;
    }

    public Long getId() {
        return id;
    }

    public Customer getCustomer() {
        return customer;
    }

    public String getTitol() {
        return titol;
    }

    public void setTitol(String titol) {
        this.titol = titol;
    }

    public String getDescripcio() {
        return descripcio;
    }

    public void setDescripcio(String descripcio) {
        this.descripcio = descripcio;
    }

    public LocalDateTime getDataObertura() {
        return dataObertura;
    }

    public void setDataObertura(LocalDateTime dataObertura) {
        this.dataObertura = dataObertura;
    }

    public String getEstat() {
        return estat;
    }

    public void setEstat(String estat) {
        this.estat = estat;
    }
}
