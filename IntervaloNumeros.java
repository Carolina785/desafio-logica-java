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

        System.out.println("\nResultados em ordem decrescente: ");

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
