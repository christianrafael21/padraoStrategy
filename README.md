# Padrão Strategy - Basquete

Este projeto demonstra a implementação do padrão de projeto Strategy aplicado ao contexto de testes em basquete.

## Contexto

O padrão Strategy é usado para calcular diferentes tipos de pontuações e estatísticas de um jogador de basquete, permitindo que o algoritmo de cálculo varie independentemente dos clientes que o utilizam.

## Estrutura

- **TipoArremesso**: Interface que define o contrato para diferentes estratégias de cálculo
- **CalculadoraPontos**: Classe contexto que usa uma estratégia para calcular pontos
- **Jogador**: Classe que representa um jogador e usa diferentes estratégias de cálculo

### Estratégias Implementadas

1. **ArremessoTresPontos**: Calcula pontos de arremessos de 3 pontos
2. **ArremessoDoisPontos**: Calcula pontos de arremessos de 2 pontos
3. **LanceLivre**: Calcula pontos de lances livres
4. **PercentualAcerto**: Calcula o percentual de acerto dos arremessos
5. **MediaPontosPorJogo**: Calcula a média de pontos por jogo

## Como executar

```bash
mvn clean test
```

## Como compilar

```bash
mvn clean compile
```
