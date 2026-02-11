package com.portfolio.sistema_di_prenotazioni.service;

import com.portfolio.sistema_di_prenotazioni.model.Film;
import com.portfolio.sistema_di_prenotazioni.repository.FilmRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class FilmService {

    @Autowired
    private FilmRepository filmRepository;

    public List<Film> tuttiIFilm() {
        return filmRepository.findAll();
    }

    public Film inserisciFilm(Film film) {
        return filmRepository.save(film);
    }
}