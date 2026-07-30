package com.AnaClara.ReservasAPI.repository;

import com.AnaClara.ReservasAPI.entities.HotelReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface HotelReservaRepository extends JpaRepository<HotelReserva, Long> {
    List<HotelReserva> findByQuarto(Integer quarto);
}