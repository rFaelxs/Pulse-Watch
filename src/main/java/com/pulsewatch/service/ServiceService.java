package com.pulsewatch.service;

import com.pulsewatch.dto.ServiceRequestDTO;
import com.pulsewatch.dto.ServiceResponseDTO;
import com.pulsewatch.exception.ResourceNotFoundException;
import com.pulsewatch.model.Service;
import com.pulsewatch.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;

import java.util.List;

@org.springframework.stereotype.Service
@RequiredArgsConstructor
public class ServiceService {

    private final ServiceRepository serviceRepository;

    public List<ServiceResponseDTO> findAll() {
        return serviceRepository.findAll()
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public List<ServiceResponseDTO> findByAtivo(Boolean stAtivo) {
        return serviceRepository.findByStAtivo(stAtivo)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public List<ServiceResponseDTO> searchByNome(String nome) {
        return serviceRepository.findByNmNomeContainingIgnoreCase(nome)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public ServiceResponseDTO findById(Long id) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Serviço", id));
        return toResponseDTO(service);
    }

    public ServiceResponseDTO create(ServiceRequestDTO dto) {
        Service service = toEntity(dto);
        Service saved = serviceRepository.save(service);
        return toResponseDTO(saved);
    }

    public ServiceResponseDTO update(Long id, ServiceRequestDTO dto) {
        Service service = serviceRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Serviço", id));

        service.setNmNome(dto.getNmNome());
        service.setDsUrl(dto.getDsUrl());
        service.setNmMetodo(dto.getNmMetodo());
        service.setNrIntervalo(dto.getNrIntervalo());
        service.setNrStatusEsperado(dto.getNrStatusEsperado());
        service.setStAtivo(dto.getStAtivo());

        Service updated = serviceRepository.save(service);
        return toResponseDTO(updated);
    }

    public void delete(Long id) {
        if (!serviceRepository.existsById(id)) {
            throw new ResourceNotFoundException("Serviço", id);
        }
        serviceRepository.deleteById(id);
    }

    // ========================
    // Conversões DTO <-> Entity
    // ========================

    private ServiceResponseDTO toResponseDTO(Service entity) {
        return ServiceResponseDTO.builder()
                .cdService(entity.getCdService())
                .nmNome(entity.getNmNome())
                .dsUrl(entity.getDsUrl())
                .nmMetodo(entity.getNmMetodo())
                .nrIntervalo(entity.getNrIntervalo())
                .nrStatusEsperado(entity.getNrStatusEsperado())
                .stAtivo(entity.getStAtivo())
                .createdAt(entity.getCreatedAt())
                .updatedAt(entity.getUpdatedAt())
                .build();
    }

    private Service toEntity(ServiceRequestDTO dto) {
        return Service.builder()
                .nmNome(dto.getNmNome())
                .dsUrl(dto.getDsUrl())
                .nmMetodo(dto.getNmMetodo())
                .nrIntervalo(dto.getNrIntervalo())
                .nrStatusEsperado(dto.getNrStatusEsperado())
                .stAtivo(dto.getStAtivo())
                .build();
    }
}
