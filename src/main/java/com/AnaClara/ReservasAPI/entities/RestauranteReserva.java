package com.AnaClara.ReservasAPI.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class RestauranteReserva extends ServicoReserva{

    private Integer mesa;
    private LocalTime horario;
    private int convidados;

    @Override
    public String processar() {
        return "Processando reserva de restaurante: mesa " + mesa +
                ", horário " + horario +
                ", convidados " + convidados +
                ", cliente " + getNome();
    }
}
