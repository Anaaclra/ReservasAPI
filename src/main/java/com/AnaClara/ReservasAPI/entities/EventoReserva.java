package com.AnaClara.ReservasAPI.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class EventoReserva extends ServicoReserva{

    private Long eventoId;
    private Integer ingresso;

    @Override
    public String processar() {
        return "Processando reserva de evento: ID do evento " + eventoId +
                ", ingresso nº " + ingresso +
                ", participante " + getNome();
    }
}
