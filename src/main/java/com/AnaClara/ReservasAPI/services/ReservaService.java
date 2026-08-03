package com.AnaClara.ReservasAPI.services;

import com.AnaClara.ReservasAPI.entities.Reserva;
import com.AnaClara.ReservasAPI.repository.ReservaRepository;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Optional;

@Service
public class ReservaService {

    private final ReservaRepository repository;

    public ReservaService(ReservaRepository repository) {
        this.repository = repository;
    }

    public Reserva criarReserva(Reserva reserva) {
        return repository.save(reserva);
    }

    public List<Reserva> listarReserva() {
        return repository.findAll();
    }

    public Optional<Reserva> buscarPorId(Long id) {
        return repository.findById(id);
    }

    public Reserva cancelarReserva(Long id) {
        Reserva reserva = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva não encontrada."));
        reserva.setStatus("CANCELADA");
        return repository.save(reserva);
    }

    public Reserva confirmarReserva(Long id) {
        Reserva reserva = repository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva não encontrada."));
        reserva.setStatus("CONFIRMADA");
        return repository.save(reserva);
    }

    public void deletarReserva(Long id) {
        repository.deleteById(id);
    }

}