import java.util.Scanner;

public class Exercicio6 {
    public static void main(String[] args) {
        Scanner e = new Scanner(System.in);
        double salario;
        System.out.println("Insira seu salario atual ");
        salario = e.nextDouble();
        if (salario < 500) {
            System.out.println("Você recebeu uma bonificação de " + (salario * 0.05)+"seu novo salario é "+((salario * 0.05)+salario));
        }
        if (salario >= 500 && salario <= 1200) {
            System.out.println("Você recebeu uma bonificação de " + (salario * 0.12)+"seu novo salario é "+((salario * 0.12)+salario));
        }
        if (salario > 1200) {
            System.out.println("Você não recebe bonificação ");
        }
        if (salario < 600) {
            System.out.println("você recebe o auxilio escola de R$ 150,00 seu novo salario é " + (salario + 150.00));
        }
        if (salario > 600) {
            System.out.println("você recebe o auxilio escola de R$ 100,00 seu novo salario é " + (salario + 100.00));
        }

    }
}

