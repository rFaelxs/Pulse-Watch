-- liquibase formatted sql

-- changeset rafael:8
-- comment: Criação da tabela alert_channels - canais de alerta por serviço
CREATE TABLE alert_channels (
    cd_alert_channel    BIGINT          IDENTITY(1,1)   NOT NULL,
    cd_service          BIGINT                          NOT NULL,
    tp_type             NVARCHAR(50)                    NOT NULL,
    ds_config_json      NVARCHAR(MAX)                   NOT NULL,
    st_ativo            BIT                             NOT NULL    DEFAULT 1,
    cd_criacao          DATETIME2                       NOT NULL    DEFAULT GETDATE(),
    cd_alteracao        DATETIME2                       NULL,

    CONSTRAINT PK_alert_channels PRIMARY KEY (cd_alert_channel),
    CONSTRAINT FK_alert_channels_service FOREIGN KEY (cd_service)
        REFERENCES services (cd_service)
        ON DELETE CASCADE
);
-- rollback DROP TABLE alert_channels;

-- changeset rafael:9
-- comment: Índice da tabela alert_channels
CREATE INDEX IX_alert_channels_cd_service ON alert_channels (cd_service);
-- rollback DROP INDEX IX_alert_channels_cd_service ON alert_channels;
