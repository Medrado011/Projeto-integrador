import  java.util.Scanner;

public class Exercicio2 {
    public static void main(String[] args) {
        Scanner e = new Scanner(System.in);
        int n1,n2;
        System.out.println("insira o primeiro numero");
        n1= e.nextInt();
        System.out.println("insira o primeiro numero");
        n2=e.nextInt();
        if (n1>n2){
            System.out.println("o maior numero é "+n1);
        }
        else {
            System.out.println("o maior numero é "+n2);
        }
    }
}
