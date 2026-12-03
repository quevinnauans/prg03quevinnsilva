# Retrospectiva - Checkpoint 1

1. A revisão de código ajudou a identificar pontos de melhoria na validação de preço e no login do projeto.
2. Corrigi a validação de preço do ProdutoService para rejeitar NaN e infinito, usando Double.isFinite(), e criei testes para esses dois casos.
3. Corrigi o login, que usava usuário e senha fixos no código: agora ele busca o usuário cadastrado em um repositório compartilhado com a tela de cadastro.
4. Mantive o histórico de movimentações como @Transient, porque nesta etapa ele é temporário de propósito, e expliquei isso na resposta da Issue.
5. Revisando o código dos colegas, aprendi a conferir se as regras de negócio valem em todos os caminhos e a escrever comentários com a linha, o problema e uma sugestão.
