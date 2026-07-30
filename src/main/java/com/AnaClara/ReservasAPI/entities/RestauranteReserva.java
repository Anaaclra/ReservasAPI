package com.AnaClara.ReservasAPI.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity
@Table(name = "tb_restaurante_reserva")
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
