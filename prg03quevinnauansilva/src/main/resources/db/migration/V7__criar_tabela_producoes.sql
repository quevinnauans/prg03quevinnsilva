CREATE TABLE producoes (
    id                   BIGSERIAL PRIMARY KEY,
    data_producao        DATE        NOT NULL,
    fruta                VARCHAR(60) NOT NULL,
    quantidade_produzida INTEGER     NOT NULL,
    status               VARCHAR(20) NOT NULL,
    produto_id           BIGINT      NOT NULL,
    entrada_id           BIGINT,
    CONSTRAINT ck_producao_status CHECK (status IN ('EM_ANDAMENTO', 'CONCLUIDA')),
    CONSTRAINT ck_producao_quantidade CHECK (quantidade_produzida > 0),
    CONSTRAINT fk_producao_produto FOREIGN KEY (produto_id) REFERENCES produtos (id),
    CONSTRAINT fk_producao_entrada FOREIGN KEY (entrada_id) REFERENCES movimentacoes_estoque (id),
    CONSTRAINT uk_producao_entrada UNIQUE (entrada_id)
);

CREATE INDEX idx_producao_produto ON producoes (produto_id);