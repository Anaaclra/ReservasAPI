package com.AnaClara.ReservasAPI.mapper;

import com.AnaClara.ReservasAPI.dto.request.ReservaRequest;
import com.AnaClara.ReservasAPI.dto.response.ReservaResponse;
import com.AnaClara.ReservasAPI.entities.Reserva;

import java.time.LocalDateTime;

public class ReservaMapper {

    public static Reserva toEntity(ReservaRequest request){
        Reserva reserva = new Reserva();
        reserva.setDataHora(LocalDateTime.now());
        reserva.setStatus(request.getStatus());
        return reserva;
    }

    public static ReservaResponse toResponse(Reserva reserva) {
        ReservaResponse response = new ReservaResponse();
        response.setId(reserva.getId());
        response.setDataHora(reserva.getDataHora());
        response.setStatus(reserva.getStatus());
        return response;
    }
}
