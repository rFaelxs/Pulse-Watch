package com.pulsewatch.dto;

import jakarta.validation.constraints.*;
import lombok.*;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class ServiceRequestDTO {

    @NotBlank(message = "O nome do serviço é obrigatório")
    @Size(max = 255, message = "O nome deve ter no máximo 255 caracteres")
    private String nmNome;

    @NotBlank(message = "A URL do serviço é obrigatória")
    @Size(max = 500, message = "A URL deve ter no máximo 500 caracteres")
    private String dsUrl;

    @Pattern(regexp = "^(GET|POST|PUT|PATCH|DELETE|HEAD|OPTIONS)$",
             message = "Método HTTP inválido. Valores aceitos: GET, POST, PUT, PATCH, DELETE, HEAD, OPTIONS")
    @Builder.Default
    private String nmMetodo = "GET";

    @Min(value = 5, message = "O intervalo mínimo é de 5 segundos")
    @Max(value = 86400, message = "O intervalo máximo é de 86400 segundos (24h)")
    @Builder.Default
    private Integer nrIntervalo = 60;

    @Min(value = 100, message = "O status code deve ser no mínimo 100")
    @Max(value = 599, message = "O status code deve ser no máximo 599")
    @Builder.Default
    private Short nrStatusEsperado = 200;

    @Builder.Default
    private Boolean stAtivo = true;
}
