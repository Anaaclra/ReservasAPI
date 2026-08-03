package com.AnaClara.ReservasAPI.dto.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class ReservaResponse {
    private Long id;
    private LocalDateTime dataHora;
    private String status;
}
