package com.portfolio.sistema_di_prenotazioni.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Sala {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String nome; // Es. "Sala Rossa"

    @Column(nullable = false)
    private Integer capienza; // Es. 150 posti
}