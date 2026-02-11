package com.portfolio.sistema_di_prenotazioni.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Prenotazione {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private LocalDateTime dataPrenotazione = LocalDateTime.now(); // Data di acquisto

    @Column(nullable = false)
    private Integer numeroPosti; // Quanti biglietti ha comprato

    @ManyToOne
    @JoinColumn(name = "spettacolo_id", nullable = false)
    private Spettacolo spettacolo;
}