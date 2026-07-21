package com.pulsewatch.controller;

import com.pulsewatch.dto.ServiceRequestDTO;
import com.pulsewatch.dto.ServiceResponseDTO;
import com.pulsewatch.service.ServiceService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/services")
@RequiredArgsConstructor
@Tag(name = "Services", description = "Gerenciamento de serviços monitorados")
public class ServiceController {

    private final ServiceService serviceService;

    @GetMapping
    @Operation(summary = "Listar todos os serviços",
               description = "Retorna todos os serviços cadastrados. Pode filtrar por status ativo ou buscar por nome.")
    public ResponseEntity<List<ServiceResponseDTO>> findAll(
            @RequestParam(required = false) Boolean ativo,
            @RequestParam(required = false) String nome) {

        List<ServiceResponseDTO> services;

        if (nome != null && !nome.isBlank()) {
            services = serviceService.searchByNome(nome);
        } else if (ativo != null) {
            services = serviceService.findByAtivo(ativo);
        } else {
            services = serviceService.findAll();
        }

        return ResponseEntity.ok(services);
    }

    @GetMapping("/{id}")
    @Operation(summary = "Buscar serviço por ID",
               description = "Retorna os detalhes de um serviço específico pelo seu ID.")
    public ResponseEntity<ServiceResponseDTO> findById(@PathVariable Long id) {
        return ResponseEntity.ok(serviceService.findById(id));
    }

    @PostMapping
    @Operation(summary = "Criar novo serviço",
               description = "Cadastra um novo serviço/endpoint para ser monitorado.")
    public ResponseEntity<ServiceResponseDTO> create(@Valid @RequestBody ServiceRequestDTO dto) {
        ServiceResponseDTO created = serviceService.create(dto);
        return ResponseEntity.status(HttpStatus.CREATED).body(created);
    }

    @PutMapping("/{id}")
    @Operation(summary = "Atualizar serviço",
               description = "Atualiza os dados de um serviço existente.")
    public ResponseEntity<ServiceResponseDTO> update(
            @PathVariable Long id,
            @Valid @RequestBody ServiceRequestDTO dto) {
        return ResponseEntity.ok(serviceService.update(id, dto));
    }

    @DeleteMapping("/{id}")
    @Operation(summary = "Remover serviço",
               description = "Remove um serviço e todos os seus pings associados.")
    public ResponseEntity<Void> delete(@PathVariable Long id) {
        serviceService.delete(id);
        return ResponseEntity.noContent().build();
    }
}
