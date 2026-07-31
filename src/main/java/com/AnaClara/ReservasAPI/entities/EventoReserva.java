package com.AnaClara.ReservasAPI.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity
//@Table(name = "tb_evento_reserva")
public class EventoReserva extends ServicoReserva{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long eventoId;

    private Integer ingresso;

    @Override
    public String processar() {
        return "Processando reserva de evento: ID do evento " + eventoId +
                ", ingresso nº " + ingresso +
                ", participante " + getNome();
    }
}
