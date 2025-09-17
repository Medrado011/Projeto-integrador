import java.util.Scanner;

public class Exercicio3 {
    public static void main(String[] args) {
        Scanner e = new Scanner(System.in);
        int n1, n2, n3;
        System.out.println("insira o primeiro numero");
        n1 = e.nextInt();
        System.out.println("insira o primeiro numero");
        n2 = e.nextInt();
        System.out.println("insira o primeiro numero");
        n3 = e.nextInt();
        if (n1 > n2 && n2 > n3) {
            System.out.println("a ordem é " + n1 + n2 + n3);
        }
        if (n2 > n1 && n1 > n3) {
            System.out.println("a ordem é " + n2 + n1 + n3);
        }
        if (n3 > n2 && n2 > n1) {
            System.out.println("a ordem é " + n3 + " " + n2 + " " + n1);
        }
        if (n1 > n3 && n3 > n2) {
            System.out.println("a ordem é " + n1 + n3 + n2);
        }
        if (n2 > n3 && n3 > n1) {
            System.out.println("a ordem é " + n2 + n3 + n1);
        }
    }
}
