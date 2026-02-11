package com.portfolio.sistema_di_prenotazioni.model;

import jakarta.persistence.*;
import lombok.Data;
import java.time.LocalDateTime;

@Entity
@Data
public class Spettacolo {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private LocalDateTime orarioInizio; // Data e ora (Anno-Mese-Giorno Ora:Minuti)

    @Column(nullable = false)
    private Double prezzo;

    // RELAZIONI (Foreign Keys)

    @ManyToOne // Molti spettacoli possono mostrare lo stesso Film
    @JoinColumn(name = "film_id", nullable = false) // Crea la colonna 'film_id' nel DB
    private Film film;

    @ManyToOne // Molti spettacoli possono avvenire nella stessa Sala (in orari diversi)
    @JoinColumn(name = "sala_id", nullable = false) // Crea la colonna 'sala_id' nel DB
    private Sala sala;
}