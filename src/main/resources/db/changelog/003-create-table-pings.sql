-- liquibase formatted sql

-- changeset rafael:4
-- comment: Criação da tabela pings - registra pings realizados contra os serviços
CREATE TABLE pings (
    cd_ping             BIGINT          IDENTITY(1,1)   NOT NULL,
    cd_service          BIGINT                          NOT NULL,
    nr_status_code      SMALLINT                        NULL,
    nr_tempo_resposta_ms INT                            NULL,
    st_sucesso          BIT                             NOT NULL    DEFAULT 0,
    ds_erro             NVARCHAR(MAX)                   NULL,
    dt_verificacao      DATETIME2                       NOT NULL,
    cd_criacao          DATETIME2                       NOT NULL    DEFAULT GETDATE(),
    cd_alteracao        DATETIME2                       NULL,

    CONSTRAINT PK_pings PRIMARY KEY (cd_ping),
    CONSTRAINT FK_pings_service FOREIGN KEY (cd_service)
        REFERENCES services (cd_service)
        ON DELETE CASCADE
);
-- rollback DROP TABLE pings;

-- changeset rafael:5
-- comment: Índices da tabela pings
CREATE INDEX IX_pings_cd_service ON pings (cd_service);
CREATE INDEX IX_pings_dt_verificacao ON pings (dt_verificacao DESC);
-- rollback DROP INDEX IX_pings_dt_verificacao ON pings;
-- rollback DROP INDEX IX_pings_cd_service ON pings;
