package com.pulsewatch.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "alert_channels")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class AlertChannel {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cd_alert_channel")
    private Long cdAlertChannel;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cd_service", nullable = false)
    private Service service;

    @Column(name = "tp_type", nullable = false, length = 50)
    private String tpType;

    @Column(name = "ds_config_json", nullable = false, columnDefinition = "NVARCHAR(MAX)")
    private String dsConfigJson;

    @Column(name = "st_ativo", nullable = false)
    @Builder.Default
    private Boolean stAtivo = true;

    @CreationTimestamp
    @Column(name = "cd_criacao", updatable = false)
    private LocalDateTime cdCriacao;

    @UpdateTimestamp
    @Column(name = "cd_alteracao")
    private LocalDateTime cdAlteracao;
}
