# ATIVIDADE 24 - SPRING DATA

**Lombok e log no projeto**

### Evidência 1: o código encolheu

```
prg03quevinnauansilva/pom.xml                      | 17 +++++-
 .../infrastructure/entity/PersistenceEntity.java   | 12 ++---
 .../sertaofrut/controller/ProdutoController.java   |  7 +--
 .../br/com/ifba/sertaofrut/entity/Produto.java     | 62 ++++++++--------------
 .../ifba/sertaofrut/service/ProdutoService.java    | 21 +++++---
 .../main/resources/application.properties.exemplo  |  2 +-
 6 files changed, 43 insertions(+), 63 deletions(-)
```

**Linhas apagadas no total: 63**

## Task 03: A prova, a suíte não muda

Rodei a suíte completa. Todos os testes passaram, e **nenhum arquivo de `src/test/` aparece** na lista do `git diff --stat`.

### Evidência 2: a suíte percebeu a mudança?

```
Tests run: 40, Failures: 0, Errors: 0
BUILD SUCCESS
```

### Evidência 3: o sistema parou de gritar no console

**Quantas linhas você apagou?** Foram **63** linhas removidas no total (veja a Evidência 1).
