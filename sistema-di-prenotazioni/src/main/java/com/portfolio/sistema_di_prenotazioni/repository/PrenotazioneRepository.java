package com.portfolio.sistema_di_prenotazioni.repository;

import com.portfolio.sistema_di_prenotazioni.model.Prenotazione;
import com.portfolio.sistema_di_prenotazioni.model.Spettacolo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface PrenotazioneRepository extends JpaRepository<Prenotazione, Long> {

    // Trova tutte le prenotazioni di uno spettacolo
    List<Prenotazione> findBySpettacolo(Spettacolo spettacolo);

    // QUERY CUSTOM: Somma i posti già prenotati per uno spettacolo specifico
    @Query("SELECT SUM(p.numeroPosti) FROM Prenotazione p WHERE p.spettacolo.id = :spettacoloId")
    Integer sommaPostiPrenotati(Long spettacoloId);
}