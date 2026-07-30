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
public class HotelReserva extends ServicoReserva{

    private Integer quarto;
    private LocalDate checkIn;
    private LocalDate checkOut;

    @Override
    public String processar() {
        return "Processando reserva de hotel para " + getNome() +
                " no quarto " + quarto +
                " de " + checkIn + " até " + checkOut;
    }
}
