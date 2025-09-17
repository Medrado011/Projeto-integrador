import java.util.Scanner;

public class Exercicio7 {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Informe a venda média mensal do produto: ");
        double vendaMedia = sc.nextDouble();
        System.out.print("Informe o preço atual do produto: ");
        double precoAtual = sc.nextDouble();
        double novoPreco = precoAtual;
        if (vendaMedia < 500 && precoAtual < 30) {
            novoPreco = precoAtual * 1.10;
            System.out.println("Reajuste aplicado: aumento de 10%");
        } else if (vendaMedia >= 500 && vendaMedia < 1200 && precoAtual >= 30 && precoAtual < 80) {
            novoPreco = precoAtual * 1.15;
            System.out.println("Reajuste aplicado: aumento de 15%");
        } else if (vendaMedia >= 1200 && precoAtual >= 80) {
            novoPreco = precoAtual * 0.80;
            System.out.println("Reajuste aplicado: diminuição de 20%");
        } else {
            System.out.println("Nenhum reajuste aplicado para este produto.");
        }
        System.out.printf("Preço original: R$ %.2f%n", precoAtual);
        System.out.printf("Novo preço: R$ %.2f%n", novoPreco);

    }
}
