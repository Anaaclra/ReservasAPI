package com.AnaClara.ReservasAPI.dto.request;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservaRequest {
    private Long id;
    private LocalDateTime dataHora;
    private String status;
}