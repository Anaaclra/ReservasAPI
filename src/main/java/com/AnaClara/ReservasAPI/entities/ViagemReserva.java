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
@Table(name = "tb_viagem_reserva")
public class ViagemReserva extends ServicoReserva{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String origem;
    private String destino;
    private Integer assento;

    @Override
    public String processar() {
        return "Processando reserva de viagem: origem " + origem +
                ", destino " + destino +
                ", assento " + assento +
                ", passageiro " + getNome();
    }
}
