package com.pulsewatch.controller;

import com.pulsewatch.dto.PingResponseDTO;
import com.pulsewatch.service.PingService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import lombok.RequiredArgsConstructor;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
@Tag(name = "Pings", description = "Consulta de resultados de checagem (pings)")
public class PingController {

    private final PingService pingService;

    @GetMapping("/services/{serviceId}/pings")
    @Operation(summary = "Listar pings de um serviço",
               description = "Retorna todos os pings de um serviço específico, ordenados do mais recente para o mais antigo. "
                       + "Opcionalmente filtra por período (inicio e fim).")
    public ResponseEntity<List<PingResponseDTO>> findByService(
            @PathVariable Long serviceId,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime inicio,
            @RequestParam(required = false) @DateTimeFormat(iso = DateTimeFormat.ISO.DATE_TIME) LocalDateTime fim) {

        List<PingResponseDTO> pings;

        if (inicio != null && fim != null) {
            pings = pingService.findByServiceAndPeriod(serviceId, inicio, fim);
        } else {
            pings = pingService.findByService(serviceId);
        }

        return ResponseEntity.ok(pings);
    }

    @GetMapping("/pings/{id}")
    @Operation(summary = "Buscar ping por ID",
               description = "Retorna os detalhes de um ping específico pelo seu ID.")
    public ResponseEntity<PingResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(pingService.findById(id));
    }
}
