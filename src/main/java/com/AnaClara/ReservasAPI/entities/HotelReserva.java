package com.AnaClara.ReservasAPI.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity
@Table(name = "tb_hotel_reserva")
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
