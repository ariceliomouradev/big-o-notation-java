# Big-O - Definição, Exemplos e Benchmark (Versão Java)

Resumidamente, o Big-O é uma classificação da complexidade de um algoritmo com base no seu custo de tempo de processamento e uso de memória.

[🇺🇸 Read the English version](README.md)

![Big-O Complexity Chart](assets/big-o-notation-java.png)

## Agradecimentos e Créditos 🙌
Este projeto é uma versão em **Java** inspirada no repositório original em C# criado por **[Eduardo Pires](https://github.com/EduardoPires/big-o-notation)**. 

Com o estudo do material original disponibilizado por ele, pude finalmente compreender de forma clara a notação Big-O. A partir desse aprendizado, resolvi reescrever e adaptar o projeto inteiro como parte dos meus estudos pessoais na linguagem Java. Todo o crédito da ideia original e estrutura teórica pertence a ele.

## Notações Big-O

As notações Big-O são notações matemáticas utilizadas para descrever a complexidade de um algoritmo, mostrando como o tempo de execução cresce à medida que os dados de entrada aumentam.

* **O(1) (Constante):** Não há crescimento no número de operações, não depende do volume de dados (n).
* **O(log n) (Logarítmica):** O crescimento do número de operações é menor que o crescimento do número de itens (ex: Busca Binária).
* **O(n) (Linear):** O crescimento no número de operações é diretamente proporcional ao crescimento dos itens.
* **O(n log n) (Linearítmica):** Muito comum em algoritmos de ordenação eficientes (como Merge Sort).
* **O(n^2) (Quadrática):** Ocorre quando os itens de dados são processados aos pares (loops aninhados).
* **O(2^n) (Exponencial):** Conforme `n` aumenta, o tempo de processamento dobra.
* **O(n!) (Fatorial):** O número de instruções executadas cresce incrivelmente rápido, inviável em cenários reais maiores.

## 🚀 Como executar o projeto na sua máquina

Certifique-se de ter o [Java JDK](https://www.oracle.com/java/technologies/downloads/) instalado.

1. Abra o terminal e navegue até a pasta do projeto.
2. Compile o código fonte com o comando:
   ```bash
   javac BigONotation.java