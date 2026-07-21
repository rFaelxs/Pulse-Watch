package com.pulsewatch.dto;

import lombok.*;

import java.time.LocalDateTime;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class PingResponseDTO {

    private Long cdPing;
    private Long cdService;
    private String nmNomeService;
    private Short nrStatusCode;
    private Integer nrTempoRespostaMs;
    private Boolean stSucesso;
    private String dsErro;
    private LocalDateTime dtVerificacao;
    private LocalDateTime createdAt;
}
