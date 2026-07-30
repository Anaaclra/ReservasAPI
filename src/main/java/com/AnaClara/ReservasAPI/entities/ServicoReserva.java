package com.AnaClara.ReservasAPI.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public abstract class ServicoReserva {

    private Long id;
    private String nome;
    private String tipo;

    // Método que retorna mensagem ao processar reserva
    public abstract String processar();

}
