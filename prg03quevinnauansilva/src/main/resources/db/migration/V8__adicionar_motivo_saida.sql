ALTER TABLE movimentacoes_estoque ADD COLUMN motivo VARCHAR(10);

ALTER TABLE movimentacoes_estoque
    ADD CONSTRAINT ck_movimentacao_motivo
    CHECK (motivo IS NULL OR (tipo = 'SAIDA' AND motivo IN ('VENDA', 'AMOSTRA')));