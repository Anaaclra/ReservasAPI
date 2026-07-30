package com.AnaClara.ReservasAPI.repository;

import com.AnaClara.ReservasAPI.entities.ServicoReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ServicoReservaRepository extends JpaRepository<ServicoReserva, Long> {
}
