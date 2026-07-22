package com.pulsewatch.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceResponseDTO {

    private Long cdService;
    private String nmNome;
    private String dsUrl;
    private String nmMetodo;
    private Integer nrIntervalo;
    private Short nrStatusEsperado;
    private Boolean stAtivo;
    private LocalDateTime cdCriacao;
    private LocalDateTime cdAlteracao;
}
