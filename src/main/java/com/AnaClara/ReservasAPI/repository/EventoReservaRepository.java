package com.AnaClara.ReservasAPI.repository;

import com.AnaClara.ReservasAPI.entities.EventoReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface EventoReservaRepository extends JpaRepository<EventoReserva, Long> {
    List<EventoReserva> findByEventoId(Long eventoId);
}
