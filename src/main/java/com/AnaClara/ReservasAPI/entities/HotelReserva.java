package com.AnaClara.ReservasAPI.entities;

import jakarta.persistence.*;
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

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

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
