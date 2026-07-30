package com.AnaClara.ReservasAPI.repository;

import com.AnaClara.ReservasAPI.entities.RestauranteReserva;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface RestauranteReservaRepository extends JpaRepository<RestauranteReserva, Long> {
    List<RestauranteReserva> findByMesa(Integer mesa);
}

