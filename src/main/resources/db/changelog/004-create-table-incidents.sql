-- liquibase formatted sql

-- changeset rafael:6
-- comment: Criação da tabela incidents - incidentes detectados nos serviços
CREATE TABLE incidents (
    cd_incident         BIGINT          IDENTITY(1,1)   NOT NULL,
    cd_service          BIGINT                          NOT NULL,
    dt_started          DATETIME2                       NOT NULL,
    dt_resolved         DATETIME2                       NULL,
    st_status           NVARCHAR(50)                    NOT NULL,
    cd_criacao          DATETIME2                       NOT NULL    DEFAULT GETDATE(),
    cd_alteracao        DATETIME2                       NULL,

    CONSTRAINT PK_incidents PRIMARY KEY (cd_incident),
    CONSTRAINT FK_incidents_service FOREIGN KEY (cd_service)
        REFERENCES services (cd_service)
        ON DELETE CASCADE
);
-- rollback DROP TABLE incidents;

-- changeset rafael:7
-- comment: Índices da tabela incidents
CREATE INDEX IX_incidents_cd_service ON incidents (cd_service);
CREATE INDEX IX_incidents_st_status ON incidents (st_status);
-- rollback DROP INDEX IX_incidents_st_status ON incidents;
-- rollback DROP INDEX IX_incidents_cd_service ON incidents;
