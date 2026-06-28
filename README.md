# Big-O - Definition, Examples and Benchmark (Java Edition)

In a nutshell, Big-O is a rating for the complexity of an algorithm based on its cost in terms of processing time or space requirements.

[🇧🇷 Leia a versão em Português](README.pt-BR.md)

![Big-O Complexity Chart](assets/big-o-notation-java.png)

## Acknowledgments & Credits 🙌
This project is a **Java** adaptation inspired by the original C# repository created by **[Eduardo Pires](https://github.com/EduardoPires/big-o-notation)**.

By studying his original material, I was able to clearly understand Big-O notation. Using that knowledge, I decided to adapt the entire project to Java as part of my personal studies. All credit for the original idea and theoretical structure goes to him.

## Big-O Notations

* **O(1) (Constant):** There is no growth in the number of operations.
* **O(log n) (Logarithmic):** The growth in operations is less than the growth of items (e.g., Binary Search).
* **O(n) (Linear):** The growth is directly proportional to the number of items.
* **O(n log n) (Linearithmic):** Common in efficient sorting algorithms (e.g., Merge Sort).
* **O(n^2) (Quadratic):** Occurs when items are processed in pairs (nested loops).
* **O(2^n) (Exponential):** Processing time doubles with each new element.
* **O(n!) (Factorial):** Instructions grow incredibly fast, making it unusable for large data.

## 🚀 How to Run the Benchmark

Make sure you have [Java JDK](https://www.oracle.com/java/technologies/downloads/) installed.

1. Open your terminal and navigate to the project folder.
2. Compile the source code:
   ```bash
   javac BigONotation.java