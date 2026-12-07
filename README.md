# Design Patterns com Java — Singleton, Strategy e Facade

Projeto do bootcamp **Itaú — Java com Inteligência Artificial** (DIO),
módulo _Fundamentos da Web e Boas Práticas de Desenvolvimento com Java_:
_Design Patterns com Java: Dos Clássicos (GoF) ao Spring Framework_.

Baseado no laboratório oficial da DIO
[`lab-padroes-projeto-java`](https://github.com/digitalinnovationone/lab-padroes-projeto-java),
com evolução própria: uma demonstração consolidada
(`BancoDemonstrativo`) que exercita os três padrões em um único fluxo
e verifica explicitamente a identidade das instâncias Singleton.

## Padrões implementados

| Padrão | Onde está | Ideia |
|---|---|---|
| **Singleton** | `one.digitalinnovation.gof.singleton` (`SingletonEager`, `SingletonLazy`, `SingletonLazyHolder`) e `subsistema2.cep.CepApi` | Uma única instância para toda a aplicação, acessível por um ponto global controlado. |
| **Strategy** | `one.digitalinnovation.gof.strategy` (`Comportamento`, `ComportamentoNormal`, `ComportamentoDefensivo`, `ComportamentoAgressivo`, `Robo`) | O comportamento de `Robo.mover()` muda em tempo de execução trocando a estratégia injetada via `setComportamento(...)`, sem `if/else` espalhado pelo código cliente. |
| **Facade** | `one.digitalinnovation.gof.facade.Facade` sobre os subsistemas `subsistema2.cep.CepApi` e `subsistema1.crm.CrmService` | Um único ponto de entrada simples (`migrarCliente`) esconde a sequência de chamadas entre subsistemas independentes. |

## Estrutura

```
src/
  one/digitalinnovation/gof/
    Test.java                  # demonstração original do laboratório DIO
    BancoDemonstrativo.java    # evolução: fluxo único com verificação de Singleton
    singleton/  strategy/  facade/
  subsistema1/crm/CrmService.java
  subsistema2/cep/CepApi.java
```

## Como compilar e executar (Java puro, sem dependências)

Requer apenas um JDK (o projeto foi validado com Java 21):

```bash
# a partir da raiz do repositório
javac -encoding UTF-8 -d out $(find src -name "*.java")

# demonstração original do lab DIO
java -cp out one.digitalinnovation.gof.Test

# demonstração consolidada (evolução deste repositório)
java -cp out one.digitalinnovation.gof.BancoDemonstrativo
```

Saída esperada da demonstração consolidada (trecho):

```
=== Singleton ===
Singleton OK (mesma instância nas 3 variantes): true

=== Strategy ===
Movendo-se normalmente...
Movendo-se defensivamente...
Movendo-se agressivamente...

=== Facade ===
Cliente salvo no sistema de CRM:
Noe Junior
14801788
Araraquara
SP
```

> Os subsistemas `CepApi`/`CrmService` são mocks didáticos do lab
> original (retornam cidade/estado fixos), mantidos propositalmente
> para focar nos padrões, não em integração real.

## Evoluções em relação ao repositório original

- Nova classe `BancoDemonstrativo` integrando os três padrões em um
  único programa executável, com falha explícita (`IllegalStateException`)
  caso a identidade Singleton seja violada.
- README com mapa padrão → pacote, comandos de compilação/execução
  sem Maven/Gradle e saída esperada.
- Correção de encoding em comentário de `SingletonLazy` (UTF-8).

## Créditos

Implementações originais de Singleton/Strategy/Facade do laboratório
“Explorando Padrões de Projetos na Prática com Java”, da Digital
Innovation One (autor original das aulas: falvojr). Este repositório
é a entrega/evolução do desafio de projeto do bootcamp Itaú Java com IA.
