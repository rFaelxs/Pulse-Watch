package com.pulsewatch.model;

import java.time.LocalDateTime;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.Table;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

//service_id, status, response_time_ms, status_code, error_message, checked_at

@Entity
@Table(name = "checks")
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Check {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cd_check")
    private Long cdCheck;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cd_service", nullable = false)
    private Service service;

    @Column(name = "st_status")
    private boolean stStatus;

    @Column(name = "tp_resposta")
    private float tpResposta;

    @Column(name = "ds_erro")
    private String dsErro;

    @Column(name = "dt_criacao")
    private LocalDateTime dtCriacao;

    @Column(name = "dt_alteracao")
    private LocalDateTime dtAlteracao;

}
