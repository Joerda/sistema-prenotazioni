package com.portfolio.sistema_di_prenotazioni.repository;

import com.portfolio.sistema_di_prenotazioni.model.Film;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface FilmRepository extends JpaRepository<Film, Long> {
    // grazie a import org.springframework.data.jpa.repository.JpaRepository; importo tutti
    // i metodi per creare o eliminare entita'
}