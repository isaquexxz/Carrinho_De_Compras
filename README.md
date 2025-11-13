
-----

# 🛒 Projeto Carrinho de Compras (Console)

Um projeto acadêmico simples em Java que simula um sistema de carrinho de compras via console. O objetivo principal é aplicar e demonstrar conceitos fundamentais de Programação Orientada a Objetos (POO).

O sistema guia o usuário através da criação de um carrinho, adição de itens e, ao final, coleta de dados de endereço e formatação de datas.

## ✨ Funcionalidades Principais

* **Criação de Carrinho:** O usuário pode nomear e descrever seu carrinho.
* **Menu Interativo:** Um menu de console permite ao usuário navegar pelas opções.
* **Adicionar Itens:** Funcionalidade para adicionar múltiplos itens ao carrinho.
* **Visualizar Carrinho:** Lista todos os itens atualmente no carrinho.
* **Coleta de Dados:** O sistema solicita dados do usuário, como nome, data e endereço ao finalizar.
* **Formatação de Data:** Demonstra a capacidade de processar uma data (DD/MM/AAAA) e exibi-la em diferentes formatos (Brasil vs. EUA).

## 🚀 Conceitos de POO Demonstrados

Este projeto serve como uma prática para os seguintes pilares e conceitos de POO:

* **Classes e Objetos:** O projeto é estruturado em classes distintas, cada uma com sua responsabilidade:
    * `Main`: Orquestra a aplicação e gerencia o fluxo do usuário.
    * `Carrinho`: Representa o carrinho de compras, gerenciando uma lista de itens.
    * `Endereco`: Modela o endereço do usuário.
    * `Data`: Modela e processa datas, manipulando strings para formatá-las.
* **Encapsulamento:** As classes possuem atributos e métodos para interagir com seus dados (embora getters/setters completos possam ser uma melhoria futura).
* **Abstração (Interfaces):** O uso de `DataInicio` e `DataFim` demonstra como uma classe pode assinar "contratos" para implementar comportamentos específicos.
* **Estruturas de Dados:** Uso de `ArrayList` na classe `Carrinho` para armazenar uma coleção dinâmica de itens.
* **Entrada de Usuário:** Gerenciamento de entrada de dados do console utilizando `java.util.Scanner`.

## 🛠️ Tecnologias Utilizadas

* **Java** (Core)
* **`java.util.Scanner`** (Para entrada de dados no console)
* **`java.util.ArrayList`** (Para gerenciamento da lista de itens)

## 🏁 Como Executar o Projeto

Você pode executar este projeto de duas maneiras:

### 1\. Via IDE (Recomendado)

1.  Clone este repositório: `git clone [URL_DO_SEU_REPOSITORIO]`
2.  Abra o projeto na sua IDE favorita (IntelliJ, Eclipse, VS Code, etc.).
3.  Localize o arquivo `src/CarrinhoDeCompras/Main.java`.
4.  Execute o método `main()` (geralmente clicando com o botão direito e selecionando "Run").

### 2\. Via Linha de Comando (Terminal)

1.  Clone o repositório e navegue até a pasta `src`:
    ```bash
    git clone [URL_DO_SEU_REPOSITORIO]
    cd [NOME_DO_PROJETO]/src
    ```
2.  Compile todos os arquivos Java do pacote:
    ```bash
    javac CarrinhoDeCompras/*.java
    ```
3.  Execute a classe `Main`:
    ```bash
    java CarrinhoDeCompras.Main
    ```

-----