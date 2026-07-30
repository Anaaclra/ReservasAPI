package com.AnaClara.ReservasAPI.repository;

import com.AnaClara.ReservasAPI.entities.Reserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository
public interface ReservaRepository extends JpaRepository<Reserva, Long> {
    Reserva findByStatus(String status);
    Reserva findByUsuarioId(Long usuarioId);
}
