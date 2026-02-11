package com.portfolio.sistema_di_prenotazioni.controller;

import com.portfolio.sistema_di_prenotazioni.model.Film;
import com.portfolio.sistema_di_prenotazioni.service.FilmService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/films") // Tutte le chiamate inizieranno con questo indirizzo
public class FilmController {

    @Autowired
    private FilmService filmService;

    @GetMapping
    public List<Film> getFilms() {
        return filmService.tuttiIFilm();
    }

    @PostMapping
    public Film addFilm(@RequestBody Film film) {
        return filmService.inserisciFilm(film);
    }
}