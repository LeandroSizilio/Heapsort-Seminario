# Heapsort — Seminário de Métodos de Ordenação

**Grupo:** Heapsort
**Tema:** Heapsort (método de ordenação baseado em heap binário)
**Disciplina:** Estrutura de Dados Lineares — TADS/IFRN, 2026.2
**Professor:** André Almeida

**Integrantes:**
- Giovanna Gabrielle Albuquerque de Moura
- Leandro Sizilio
- João Victor

---

## Sobre este repositório

Este repositório reúne os artefatos do seminário **"Métodos de Ordenação e Tabelas Hash"** da disciplina de Estrutura de Dados Lineares. O nosso grupo ficou com o **Heapsort**.

O seminário tem três partes:

| # | Artefato | Onde está |
|---|---|---|
| 1 | Guia de estudo (teoria e prática do heapsort) | Slides da apresentação: [`Slides/Heapsort_Seminario.pdf`](Slides/Heapsort_Seminario.pdf) |
| 2 | Situação-problema e solução em Java | Enunciado abaixo, entrada em [`entradas/exemplo.txt`](entradas/exemplo.txt) e código em [`src/`](src/main/java/br/com/edl20262) |
| 3 | Apresentação | [`Slides/Heapsort_Seminario.pdf`](Slides/Heapsort_Seminario.pdf) (até 30 minutos, em 02/12) |

O guia foi feito para um colega que nunca viu o assunto. Ele explica o que é um heap, como a árvore é guardada dentro de um vetor, as duas fases do heapsort com simulação passo a passo, o código em Java, a complexidade e a comparação com outros métodos de ordenação.

## Estrutura

```
.
├── README.md
├── Slides/
│   └── Heapsort_Seminario.pdf         # guia de estudo + apresentação
├── entradas/
│   └── exemplo.txt                    # entrada de exemplo do problema
└── src/main/java/br/com/edl20262/
    ├── estruturas/
    │   └── HeapSort.java              # o algoritmo (int[] e versão genérica com Comparator)
    └── aplicacoes/lanche/
        └── FilaLanche.java            # solução da situação-problema
```

---

## Heapsort em resumo

O heapsort ordena um vetor em duas fases, sem usar vetor auxiliar:

1. **Construir:** transforma o vetor em um **max heap** (todo pai ≥ seus filhos). Começa no índice `n/2 − 1` e vai até 0, descendo cada nó.
2. **Extrair:** troca a raiz (o maior) com o último elemento do heap, diminui o heap em uma posição e desce a nova raiz. Repete até sobrar um elemento.

Com índices a partir de 0, os filhos do índice `i` ficam em `2i + 1` e `2i + 2`, e o pai fica em `(i − 1) / 2`.

| | Custo |
|---|---|
| Construir o heap | O(n) |
| Cada descida | O(log n) |
| Total (melhor, médio e pior caso) | **O(n log n)** |
| Memória extra | **O(1)** |
| Estável? | **Não** |

---

## Situação-problema: Fila do Lanche do IFRN

### Problema
No intervalo, a cantina do IFRN tem poucos lanches, e a fila cresce rápido. Para organizar o atendimento, a cantina usa uma regra de prioridade: alunos com atendimento prioritário são servidos primeiro; entre os demais, tem preferência quem tem menos tempo até a próxima aula. Se dois alunos empatarem nesses dois critérios, é atendido primeiro quem chegou antes na fila.

A cantina tem **L** lanches e **N** alunos na fila. Descubra quais alunos recebem lanche e em que ordem são atendidos.

### Entrada, regras e saída
Leia **N** e **L** (0 ≤ N ≤ 100000, L ≥ 0). Cada uma das próximas **N** linhas contém `id prioritario minutos`, na ordem de chegada à fila, em que:
- `id` é um inteiro único entre 1 e 1000000;
- `prioritario` vale 1 se o aluno tem atendimento prioritário e 0 caso contrário;
- `minutos` é a quantidade de minutos até a próxima aula do aluno (0 ≤ minutos ≤ 600).

Regras de atendimento, nesta ordem:
1. Alunos prioritários vêm antes dos não prioritários.
2. Em empate, vem primeiro quem tem **menos minutos** até a próxima aula.
3. Em novo empate, vem primeiro quem **chegou antes** (aparece antes na entrada).

Imprima os ids dos alunos que recebem lanche, um por linha, na ordem de atendimento. Como cada aluno recebe no máximo um lanche, são impressos **min(L, N)** ids. Se N = 0 ou L = 0, imprima `NINGUEM`.

### Entrada de exemplo
```
6 5
101 0 30
205 1 50
150 0 10
320 0 30
111 1 50
400 0 5
```

### Saída esperada
```
205
111
400
150
101
```

### Explicação do exemplo
- **205** e **111** são os únicos prioritários e por isso vêm primeiro. Os dois têm 50 minutos até a próxima aula, então o desempate é pela chegada: o 205 chegou antes.
- Entre os não prioritários, a ordem por minutos é 400 (5), 150 (10), 101 (30) e 320 (30).
- **101** e **320** empatam em 30 minutos. O 101 chegou antes, então fica na frente.
- Como há só 5 lanches, o **320** fica sem lanche.

### Solução
1. Ler N e L. Se algum for 0, imprimir `NINGUEM`.
2. Ler cada aluno guardando também a **ordem de chegada** (a posição `i` na entrada).
3. Ordenar o vetor de alunos com `HeapSort.ordenar(fila, ordem)`, em que `ordem` é um `Comparator` com os três critérios.
4. Imprimir os ids dos `min(L, N)` primeiros.

**Por que guardar a chegada?** O heapsort **não é estável**: ele pode trocar a ordem de elementos iguais. Por isso o desempate pela chegada precisa estar escrito no `Comparator`. Não dá para confiar na ordem original da entrada.

**Custo:** O(N log N) para ordenar. Com N = 100.000 alunos, a solução roda em menos de 1 segundo.

---

## Como executar

**Pré-requisito:** JDK instalado (`javac` e `java` disponíveis no terminal).

Clone o repositório e entre na pasta do projeto:

```bash
git clone https://github.com/LeandroSizilio/Heap.git
cd Heap
```

### Compilar (a partir da raiz do repositório)

```bash
javac -d out src/main/java/br/com/edl20262/estruturas/HeapSort.java src/main/java/br/com/edl20262/aplicacoes/lanche/FilaLanche.java
```

### Executar com a entrada de exemplo

**Linux / macOS / Git Bash:**
```bash
java -cp out br.com.edl20262.aplicacoes.lanche.FilaLanche < entradas/exemplo.txt
```

**Windows (PowerShell):**
```powershell
Get-Content entradas/exemplo.txt | java -cp out br.com.edl20262.aplicacoes.lanche.FilaLanche
```

Também é possível rodar sem redirecionamento (`java -cp out br.com.edl20262.aplicacoes.lanche.FilaLanche`) e digitar ou colar a entrada diretamente no terminal.

---

## Referências

- CORMEN, T. et al. *Algoritmos: Teoria e Prática*. 3. ed. Elsevier, 2012. Cap. 6 (Heapsort).
- SEDGEWICK, R.; WAYNE, K. *Algorithms*. 4. ed. Addison-Wesley, 2011. Seção 2.4 (Priority Queues).
- ALMEIDA, A. *Filas de Prioridade e classe Heap*. Material de aula, Estrutura de Dados Lineares, TADS/IFRN, 2026.
