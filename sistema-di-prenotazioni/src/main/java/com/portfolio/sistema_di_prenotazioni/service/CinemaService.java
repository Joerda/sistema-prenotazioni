package com.portfolio.sistema_di_prenotazioni.service;

import com.portfolio.sistema_di_prenotazioni.model.*;
import com.portfolio.sistema_di_prenotazioni.repository.*;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.List;

@Service
public class CinemaService {

    @Autowired private SalaRepository salaRepository;
    @Autowired private SpettacoloRepository spettacoloRepository;
    @Autowired private FilmRepository filmRepository; // Ci serve per associare il film!
    @Autowired private PrenotazioneRepository prenotazioneRepository;

    public Prenotazione prenota(Long spettacoloId, int postiRichiesti) {
        // 1. Recupera lo spettacolo
        Spettacolo spettacolo = spettacoloRepository.findById(spettacoloId)
                .orElseThrow(() -> new RuntimeException("Spettacolo non trovato"));

        // 2. Conta quanti posti sono già occupati
        Integer postiOccupati = prenotazioneRepository.sommaPostiPrenotati(spettacoloId);
        if (postiOccupati == null) postiOccupati = 0; // Se è la prima prenotazione, la somma è null

        // 3. Controlla se c'è spazio (Capienza Sala - Posti Occupati)
        int capienzaTotale = spettacolo.getSala().getCapienza();
        int postiDisponibili = capienzaTotale - postiOccupati;

        if (postiRichiesti > postiDisponibili) {
            throw new RuntimeException("Mi dispiace, la sala è quasi piena! Rimangono solo " + postiDisponibili + " posti.");
        }

        // 4. Se c'è posto, salva la prenotazione
        Prenotazione nuovaPrenotazione = new Prenotazione();
        nuovaPrenotazione.setSpettacolo(spettacolo);
        nuovaPrenotazione.setNumeroPosti(postiRichiesti);

        return prenotazioneRepository.save(nuovaPrenotazione);
    }

    // --- SALE ---
    public Sala creaSala(Sala sala) {
        return salaRepository.save(sala);
    }

    public List<Sala> tutteLeSale() {
        return salaRepository.findAll();
    }

    // --- SPETTACOLI ---
    public Spettacolo creaSpettacolo(Long filmId, Long salaId, Spettacolo spettacolo) {
        // 1. Recuperiamo il Film e la Sala dal DB
        Film film = filmRepository.findById(filmId).orElseThrow(() -> new RuntimeException("Film non trovato"));
        Sala sala = salaRepository.findById(salaId).orElseThrow(() -> new RuntimeException("Sala non trovata"));

        // 2. Li associamo allo spettacolo
        spettacolo.setFilm(film);
        spettacolo.setSala(sala);

        return spettacoloRepository.save(spettacolo);
    }

    public List<Spettacolo> tuttiGliSpettacoli() {
        return spettacoloRepository.findAll();
    }
}