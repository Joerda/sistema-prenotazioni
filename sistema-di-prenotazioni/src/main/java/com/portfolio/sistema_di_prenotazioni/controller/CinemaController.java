package com.portfolio.sistema_di_prenotazioni.controller;

import com.portfolio.sistema_di_prenotazioni.model.*;
import com.portfolio.sistema_di_prenotazioni.service.CinemaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@RequestMapping("/api/cinema")
public class CinemaController {

    @Autowired private CinemaService cinemaService;

    @PostMapping("/sale")
    public Sala aggiungiSala(@RequestBody Sala sala) {
        return cinemaService.creaSala(sala);
    }

    @PostMapping("/prenota")
    public Prenotazione creaPrenotazione(@RequestParam Long spettacoloId, @RequestParam int posti) {
        return cinemaService.prenota(spettacoloId, posti);
    }

    @GetMapping("/sale")
    public List<Sala> leggiSale() {
        return cinemaService.tutteLeSale();
    }

    // Esempio URL: POST /api/cinema/spettacoli?filmId=1&salaId=1
    @PostMapping("/spettacoli")
    public Spettacolo aggiungiSpettacolo(
            @RequestParam Long filmId,
            @RequestParam Long salaId,
            @RequestBody Spettacolo spettacolo) {
        return cinemaService.creaSpettacolo(filmId, salaId, spettacolo);
    }

    @GetMapping("/spettacoli")
    public List<Spettacolo> leggiSpettacoli() {
        return cinemaService.tuttiGliSpettacoli();
    }
}