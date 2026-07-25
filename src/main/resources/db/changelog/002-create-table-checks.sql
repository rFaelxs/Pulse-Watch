-- liquibase formatted sql

-- changeset rafael:2
-- comment: Criação da tabela checks - verificações de saúde dos serviços
CREATE TABLE checks (
    cd_check            BIGINT          IDENTITY(1,1)   NOT NULL,
    cd_service          BIGINT                          NOT NULL,
    st_status           BIT                             NOT NULL    DEFAULT 0,
    tp_resposta         REAL                            NOT NULL    DEFAULT 0,
    ds_erro             NVARCHAR(MAX)                   NULL,
    dt_criacao          DATETIME2                       NULL,
    dt_alteracao        DATETIME2                       NULL,

    CONSTRAINT PK_checks PRIMARY KEY (cd_check),
    CONSTRAINT FK_checks_service FOREIGN KEY (cd_service)
        REFERENCES services (cd_service)
        ON DELETE CASCADE
);
-- rollback DROP TABLE checks;

-- changeset rafael:3
-- comment: Índices da tabela checks
CREATE INDEX IX_checks_cd_service ON checks (cd_service);
CREATE INDEX IX_checks_dt_criacao ON checks (dt_criacao DESC);
-- rollback DROP INDEX IX_checks_dt_criacao ON checks;
-- rollback DROP INDEX IX_checks_cd_service ON checks;
