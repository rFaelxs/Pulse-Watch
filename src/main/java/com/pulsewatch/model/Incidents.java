package com.pulsewatch.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;

@Entity
@Table(name = "incidents")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Incidents {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cd_incident")
    private Long cdIncident;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "cd_service", nullable = false)
    private Service service;

    @Column(name = "dt_started", nullable = false)
    private LocalDateTime dtStarted;

    @Column(name = "dt_resolved")
    private LocalDateTime dtResolved;

    @Column(name = "st_status", nullable = false, length = 50)
    private String stStatus;

    @CreationTimestamp
    @Column(name = "cd_criacao", updatable = false)
    private LocalDateTime cdCriacao;

    @UpdateTimestamp
    @Column(name = "cd_alteracao")
    private LocalDateTime cdAlteracao;
}