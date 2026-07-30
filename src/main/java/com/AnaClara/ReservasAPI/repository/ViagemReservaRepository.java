package com.AnaClara.ReservasAPI.repository;

import com.AnaClara.ReservasAPI.entities.ViagemReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ViagemReservaRepository extends JpaRepository<ViagemReserva, Long> {
    List<ViagemReserva> findByDestino(String destino);
}