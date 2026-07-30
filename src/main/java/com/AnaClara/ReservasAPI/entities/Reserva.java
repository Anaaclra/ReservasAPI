package com.AnaClara.ReservasAPI.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Reserva {

    private Long id;
    private String tipo;
    private LocalDate dataHora;
    private String status;
    private Usuario usuarioId;

    // Método que retorna mensagem ao confirmar reserva
    public String confirmar(){
        return "Reserva Confirmada.";
    }

    // Método que retorna mensagem ao cancelar reserva
    public String cancelar() {
        return "Reserva Cancelada.";
    }
}
