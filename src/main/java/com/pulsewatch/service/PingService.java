package com.pulsewatch.service;

import com.pulsewatch.dto.PingResponseDTO;
import com.pulsewatch.exception.ResourceNotFoundException;
import com.pulsewatch.model.Ping;
import com.pulsewatch.repository.PingRepository;
import com.pulsewatch.repository.ServiceRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PingService {

    private final PingRepository pingRepository;
    private final ServiceRepository serviceRepository;

    public List<PingResponseDTO> findByService(Long cdService) {
        if (!serviceRepository.existsById(cdService)) {
            throw new ResourceNotFoundException("Serviço", cdService);
        }

        return pingRepository.findByServiceCdServiceOrderByDtVerificacaoDesc(cdService)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public List<PingResponseDTO> findByServiceAndPeriod(Long cdService, LocalDateTime inicio, LocalDateTime fim) {
        if (!serviceRepository.existsById(cdService)) {
            throw new ResourceNotFoundException("Serviço", cdService);
        }

        return pingRepository.findByServiceCdServiceAndDtVerificacaoBetweenOrderByDtVerificacaoDesc(
                        cdService, inicio, fim)
                .stream()
                .map(this::toResponseDTO)
                .toList();
    }

    public PingResponseDTO findById(Long id) {
        Ping ping = pingRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Ping", id));
        return toResponseDTO(ping);
    }

    // ========================
    // Conversão Entity -> DTO
    // ========================

    private PingResponseDTO toResponseDTO(Ping entity) {
        return PingResponseDTO.builder()
                .cdPing(entity.getCdPing())
                .cdService(entity.getService().getCdService())
                .nmNomeService(entity.getService().getNmNome())
                .nrStatusCode(entity.getNrStatusCode())
                .nrTempoRespostaMs(entity.getNrTempoRespostaMs())
                .stSucesso(entity.getStSucesso())
                .dsErro(entity.getDsErro())
                .dtVerificacao(entity.getDtVerificacao())
                .createdAt(entity.getCreatedAt())
                .build();
    }
}
