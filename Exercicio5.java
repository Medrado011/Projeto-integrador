import java.util.Scanner;

public class Exercicio5 {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);
        int opcao;
        System.out.println("Menu de opções:");
        System.out.println("1. Somar dois números.");
        System.out.println("2. Raiz quadrada de um número.");
        System.out.print("Digite a opção desejada: ");
        opcao = entrada.nextInt();
        switch (opcao) {
            case 1:
                System.out.print("Digite o primeiro número: ");
                double num1 = entrada.nextDouble();
                System.out.print("Digite o segundo número: ");
                double num2 = entrada.nextDouble();
                double soma = num1 + num2;
                System.out.println("A soma é: " + soma);
                break;
            case 2:
                System.out.print("Digite um número: ");
                double num = entrada.nextDouble();
                if (num >= 0) {
                    double raiz = Math.sqrt(num);
                    System.out.println("A raiz quadrada é: " + raiz);
                } else {
                    System.out.println("Não existe raiz quadrada real de número negativo.");
                }
                break;
            default:
                System.out.println("Opção inválida!");
        }
    }
}
