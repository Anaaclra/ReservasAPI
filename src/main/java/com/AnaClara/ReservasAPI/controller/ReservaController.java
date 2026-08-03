package com.AnaClara.ReservasAPI.controller;

import com.AnaClara.ReservasAPI.dto.request.ReservaRequest;
import com.AnaClara.ReservasAPI.dto.response.ReservaResponse;
import com.AnaClara.ReservasAPI.entities.Reserva;
import com.AnaClara.ReservasAPI.mapper.ReservaMapper;
import com.AnaClara.ReservasAPI.services.ReservaService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/reservas")
public class ReservaController {

    private final ReservaService service;

    public ReservaController(ReservaService service) {
        this.service = service;
    }

    @PostMapping
    public ResponseEntity<ReservaResponse> criarReserva(@RequestBody ReservaRequest request) {
        Reserva reserva = ReservaMapper.toEntity(request);
        Reserva criada = service.criarReserva(reserva);
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(ReservaMapper.toResponse(criada));
    }


    @GetMapping
    public List<ReservaResponse> listarReservas() {
        return service.listarReserva()
                .stream()
                .map(ReservaMapper::toResponse)
                .collect(Collectors.toList());
    }

    @GetMapping("/{id}")
    public ReservaResponse buscarPorId(@PathVariable Long id) {
        Reserva reserva = service.buscarPorId(id)
                .orElseThrow(() -> new IllegalArgumentException("Reserva não encontrada."));
        return ReservaMapper.toResponse(reserva);
    }

    @PutMapping("/{id}/cancelar")
    public ReservaResponse cancelarReserva(@PathVariable Long id) {
        Reserva reserva = service.cancelarReserva(id);
        return ReservaMapper.toResponse(reserva);
    }

    @PutMapping("/{id}/confirmar")
    public ReservaResponse confirmarReserva(@PathVariable Long id) {
        Reserva reserva = service.confirmarReserva(id);
        return ReservaMapper.toResponse(reserva);
    }

    @DeleteMapping("/{id}")
    public void deletarReserva(@PathVariable Long id) {
        service.deletarReserva(id);
    }
}
