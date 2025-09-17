import java.util.Scanner;

public class Exercicio4 {
    public static void main(String[] args) {
        Scanner e=new Scanner(System.in);
        int numero;
        System.out.println("Insira seu numero: ");
        numero = e.nextInt();
        if ((numero%2)==0){
            System.out.println("numero par");
        }
        else {
            System.out.println("numero impar");
        }
    }
}
