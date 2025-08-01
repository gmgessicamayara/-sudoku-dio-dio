# Sudoku DIO 🎯

Projeto desenvolvido durante o curso de Java da DIO com o objetivo de aplicar lógica de programação, estrutura de dados e orientação a objetos de forma prática.

## 📌 Descrição

Este repositório contém a implementação de um jogo de Sudoku no terminal (e opcionalmente com interface gráfica), capaz de receber entradas personalizadas e processar o tabuleiro dinamicamente.

## 🧠 Tecnologias Utilizadas

- Java 8+
- IDE: IntelliJ

## 🧪 Como Executar

### ✅ Modo Terminal

```bash
# Compile
javac Sudoku.java

# Execute com os argumentos
java Sudoku "0,0;4,false 1,0;7,false ..."
```

### ✅ Modo Interface Gráfica

Execute a classe `MainUI.java`.

## 🎯 Argumentos de Entrada

Copie os argumentos abaixo para testar o jogo no terminal:

```
0,0;4,false 1,0;7,false 2,0;9,true 3,0;5,false 4,0;8,true 5,0;6,true 6,0;2,true 7,0;3,false 8,0;1,false 0,1;1,false 1,1;3,true 2,1;5,false 3,1;4,false 4,1;7,true 5,1;2,false 6,1;8,false 7,1;9,true 8,1;6,true ...
```

## 🗂 Organização

- `src/`: Código-fonte do Sudoku
- `ui/`: Interface gráfica com JavaFX (opcional)
- `diagrams/`: Diagramas do projeto
- `inputs/`: Testes prontos

## ✨ Melhorias Possíveis

- Validação automática da solução
- Botão de reiniciar jogo
- Sugestões de jogada
- Exportar resultado como imagem

## 🤝 Contribuição

Forks e PRs são bem-vindos! ⭐

---
