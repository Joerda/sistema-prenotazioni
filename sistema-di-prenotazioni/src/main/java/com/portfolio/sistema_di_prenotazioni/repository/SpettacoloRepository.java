package com.portfolio.sistema_di_prenotazioni.repository;




import com.portfolio.sistema_di_prenotazioni.model.Spettacolo;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface SpettacoloRepository extends JpaRepository <Spettacolo, Long> {
}
