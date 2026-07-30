package com.AnaClara.ReservasAPI.entities;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@AllArgsConstructor
@Builder
@Data
public class Usuario {

    private Long id;
    private String nome;
    private String email;
    private String telefone;

    // Método que retorna mensagem ao criar reserva
    public String criarReserva() {
        return "Reserva criada pelo usuário: " + gerarHashUsuario();
    }

    // Método que retorna mensagem ao cancelar reserva
    public String cancelarReserva() {
        return "Reserva cancelada pelo usuário: " + gerarHashUsuario();
    }

    public String gerarHashUsuario(){
        return "Usuario{nome='" + nome + '\'' +
                ", telefone='" + telefone + '\'' +
                '}';
    }
}
