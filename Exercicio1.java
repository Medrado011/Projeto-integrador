import java.util.Scanner;

public class Exercicio1 {
    public static void main(String[] args) {
        Scanner e = new Scanner(System.in);
        double nota1, nota2, nota3, media,exame;
        System.out.println("Insira sua primeira nota");
        nota1 = e.nextDouble();
        System.out.println("Insira sua segunda nota");
        nota2 = e.nextDouble();
        System.out.println("Insira sua terceira nota");
        nota3 = e.nextDouble();
        media = ((nota1 + nota2 + nota3) / 3);
        if (media >= 0 && media <= 3) {
            System.out.println("Você foi reprovado");
        }
        if (media >=3 && media<7 ){
            System.out.println("Você esta de exame");
            exame=12-media;
            System.out.println("Nota para passar "+exame);
        }
        if (media>=7 && media<=10){
            System.out.println("Aprovado");
        }
    }
}