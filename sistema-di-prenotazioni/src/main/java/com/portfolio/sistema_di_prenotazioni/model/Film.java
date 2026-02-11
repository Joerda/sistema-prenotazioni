package com.portfolio.sistema_di_prenotazioni.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity // Dice a Spring: "Questa classe deve diventare una tabella nel DB"
@Data   // Dice a Lombok: "Creami in automatico Getter, Setter e Costruttori"
public class Film {

    @Id // Questa è la Chiave Primaria
    @GeneratedValue(strategy = GenerationType.IDENTITY) // L'ID si autoincrementa (1, 2, 3...)
    private Long id;

    @Column(nullable = false) // Il titolo è obbligatorio
    private String titolo;

    private String genere;

    private Integer durataMinuti;

    @Column(length = 2000) // Permettiamo descrizioni lunghe
    private String descrizione;
}