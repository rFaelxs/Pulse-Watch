package com.pulsewatch.model;

import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.CreationTimestamp;
import org.hibernate.annotations.UpdateTimestamp;

import java.time.LocalDateTime;
import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "services")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class Service {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    @Column(name = "cd_service")
    private Long cdService;

    @Column(name = "nm_nome", nullable = false, length = 255)
    private String nmNome;

    @Column(name = "ds_url", nullable = false, length = 500)
    private String dsUrl;

    @Column(name = "nm_metodo", nullable = false, length = 10)
    @Builder.Default
    private String nmMetodo = "GET";

    @Column(name = "nr_intervalo", nullable = false)
    @Builder.Default
    private Integer nrIntervalo = 60;

    @Column(name = "nr_status_esperado", nullable = false)
    @Builder.Default
    private Short nrStatusEsperado = 200;

    @Column(name = "st_ativo", nullable = false)
    @Builder.Default
    private Boolean stAtivo = true;

    @CreationTimestamp
    @Column(name = "cd_criacao", updatable = false)
    private LocalDateTime cdCriacao;

    @UpdateTimestamp
    @Column(name = "cd_alteracao")
    private LocalDateTime cdAlteracao;

    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Ping> pings = new ArrayList<>();

    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Check> checks = new ArrayList<>();

    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<Incidents> incidents = new ArrayList<>();

    @OneToMany(mappedBy = "service", cascade = CascadeType.ALL, orphanRemoval = true)
    @Builder.Default
    private List<AlertChannel> alertChannels = new ArrayList<>();
}
