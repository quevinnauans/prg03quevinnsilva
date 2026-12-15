CREATE TABLE movimentacoes_estoque(
    id                  BIGSERIAL   PRIMARY KEY,
    tipo                VARCHAR(10) NOT NULL,
    data_movimentacao   DATE        NOT NULL,
    quantidade          INTEGER     NOT NULL,
    produto_id          BIGINT      NOT NULL,

    CONSTRAINT ck_movimentacao_tipo CHECK (tipo IN ('ENTRADA', 'SAIDA')),
    CONSTRAINT ck_movimentacao_quantidade CHECK (quantidade > 0),
    CONSTRAINT fk_movimentacao_produto FOREIGN KEY (produto_id) REFERENCES produtos (id)
);

CREATE INDEX idx_movimentacao_produto ON movimentacoes_estoque (produto_id);