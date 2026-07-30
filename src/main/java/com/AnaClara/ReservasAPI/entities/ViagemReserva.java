package com.AnaClara.ReservasAPI.entities;

import jakarta.persistence.Entity;
import jakarta.persistence.Table;
import jakarta.persistence.criteria.CriteriaBuilder;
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
