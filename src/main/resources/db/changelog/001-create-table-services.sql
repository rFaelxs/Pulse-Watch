-- liquibase formatted sql

-- changeset rafael:1
-- comment: Criação da tabela services - tabela principal do sistema
CREATE TABLE services (
    cd_service          BIGINT          IDENTITY(1,1)   NOT NULL,
    nm_nome             NVARCHAR(255)                   NOT NULL,
    ds_url              NVARCHAR(500)                   NOT NULL,
    nm_metodo           NVARCHAR(10)                    NOT NULL    DEFAULT 'GET',
    nr_intervalo        INT                             NOT NULL    DEFAULT 60,
    nr_status_esperado  SMALLINT                        NOT NULL    DEFAULT 200,
    st_ativo            BIT                             NOT NULL    DEFAULT 1,
    cd_criacao          DATETIME2                       NOT NULL    DEFAULT GETDATE(),
    cd_alteracao        DATETIME2                       NULL,

    CONSTRAINT PK_services PRIMARY KEY (cd_service)
);
-- rollback DROP TABLE services;
