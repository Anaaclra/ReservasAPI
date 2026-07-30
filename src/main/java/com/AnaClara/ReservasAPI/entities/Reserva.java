package com.AnaClara.ReservasAPI.entities;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;
import java.time.LocalDateTime;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
@Entity
@Table(name = "tb_reserva")
public class Reserva {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String tipo;
    private LocalDateTime dataHora;
    private String status;

    @ManyToOne
    @JoinColumn(name = "usuario_id") // nome da coluna no banco
    private Usuario usuarioId;

    // Método que retorna mensagem ao confirmar reserva
    public String confirmar(){
        this.status = "CONFIRMADA";
        return "Reserva Confirmada.";
    }

    // Método que retorna mensagem ao cancelar reserva
    public String cancelar() {
        this.status = "CANCELADA";
        return "Reserva Cancelada.";
    }
}
