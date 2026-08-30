# Intervalo de Números — Pares e Ímpares

Exercício desenvolvido durante os estudos em Java, com o objetivo de praticar entrada de dados via `Scanner`, laços de repetição (`for`) decrescentes e estruturas condicionais (`if-else`).

## 📋 Descrição

O programa recebe dois números do usuário (formando um intervalo) e uma opção (Par ou Ímpar). Em seguida, percorre o intervalo em ordem decrescente, exibindo apenas os números que correspondem à opção escolhida.

## ⚙️ Como funciona

1. O usuário informa o primeiro número (limite inferior do intervalo).
2. O usuário informa o segundo número (limite superior do intervalo, deve ser maior que o primeiro).
3. O usuário escolhe entre listar apenas números **pares** (opção 1) ou **ímpares** (opção 2).
4. O programa percorre o intervalo do maior para o menor número, exibindo os valores que atendem à condição escolhida.

## 💻 Código

\`\`\`java
import java.util.Scanner;
public class IntervaloNumeros {
    public static void main(String[] args) {
        var scanner = new Scanner(System.in);
        // Entrada do primeiro e segundo número
        System.out.println("Digite o primeiro número: ");
        var n1 = scanner.nextInt();
        System.out.println("Digite o segundo número (maior que o primeiro): ");
        var n2 = scanner.nextInt();
        // Escolha da opção (Par ou Ímpar)
        System.out.println("Escolha uma opção: ");
        System.out.println("1 - Par");
        System.out.println("2 - Ímpar");
        var opcao = scanner.nextInt();
        System.out.println("\\nResultados em ordem decrescente: ");
        // Laço de repetição decrescente (começa no n2 e vai até n1)
        for (var i = n2; i >= n1; i--) {
            
            if (opcao == 1) { // Se escolheu PAR
                if (i % 2 == 0) {
                    System.out.println(i);
                }
            } else if (opcao == 2) { // Se escolheu ÍMPAR
                if (i % 2 != 0) {
                    System.out.println(i);
                }
            } else {
                System.out.println("Opção inválida!");
                break; // Sai do laço se a opção for errada
            }
        }
            scanner.close();
    }
    
}
\`\`\`

## ▶️ Como executar

1. Certifique-se de ter o [JDK](https://adoptium.net) instalado (versão 8 ou superior).
2. Salve o código em um arquivo chamado `IntervaloNumeros.java`.
3. No terminal, compile e execute:
   \`\`\`bash
   javac IntervaloNumeros.java
   java IntervaloNumeros
   \`\`\`

## 📤 Exemplo de uso

\`\`\`
Digite o primeiro número: 
1
Digite o segundo número (maior que o primeiro): 
10
Escolha uma opção: 
1 - Par
2 - Ímpar
1

Resultados em ordem decrescente: 
10
8
6
4
2
\`\`\`

## 🧠 Conceitos praticados

- Leitura de dados via `Scanner`
- Uso de `var` (inferência de tipo local, Java 10+)
- Laço de repetição `for` decrescente
- Estruturas condicionais `if-else` aninhadas
- Operador módulo (`%`) para verificar paridade
- Controle de fluxo com `break`
- Boas práticas: fechamento do `Scanner` (`scanner.close()`)

## 📌 Observação

Este projeto foi desenvolvido em Java como parte dos estudos de lógica de programação, após decisão de se especializar nessa linguagem.
