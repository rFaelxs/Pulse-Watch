package com.pulsewatch.repository;

import com.pulsewatch.model.Ping;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.time.LocalDateTime;
import java.util.List;

@Repository
public interface PingRepository extends JpaRepository<Ping, Long> {

    List<Ping> findByServiceCdServiceOrderByDtVerificacaoDesc(Long cdService);

    List<Ping> findByServiceCdServiceAndDtVerificacaoBetweenOrderByDtVerificacaoDesc(
            Long cdService, LocalDateTime inicio, LocalDateTime fim);
}
