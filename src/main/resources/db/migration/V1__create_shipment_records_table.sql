-- V1__create_shipment_records_table.sql

CREATE TABLE shipment_records (
    id BIGSERIAL PRIMARY KEY,
    manifest_data TEXT,
    document_hash VARCHAR(255) NOT NULL,
    blockchain_tx_hash VARCHAR(255),
    created_at TIMESTAMP WITHOUT TIME ZONE,
    status VARCHAR(50),

    -- Ensuring our unique constraints match the JPA @Column(unique = true) annotations
    CONSTRAINT uk_shipment_document_hash UNIQUE (document_hash),
    CONSTRAINT uk_shipment_blockchain_tx UNIQUE (blockchain_tx_hash)
);