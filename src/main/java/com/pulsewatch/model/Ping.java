package com.pulsewatch.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "pings")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Ping {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cd_ping")
    private Long cdPing;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cd_service", nullable = false)
    private Service service;

    @Column(name = "nr_status_code")
    private Short nrStatusCode;

    @Column(name = "nr_tempo_resposta_ms")
    private Integer nrTempoRespostaMs;

    @Column(name = "st_sucesso", nullable = false)
    private Boolean stSucesso;

    @Column(name = "ds_erro", columnDefinition = "NVARCHAR(MAX)")
    private String dsErro;

    @Column(name = "dt_verificacao", nullable = false)
    private LocalDateTime dtVerificacao;

    @CreationTimestamp
    @Column(name = "cd_criacao", updatable = false)
    private LocalDateTime createdAt;

    @UpdateTimestamp
    @Column(name = "cd_alteracao")
    private LocalDateTime updatedAt;
}
