import java.util.Scanner;

public class Main {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        double peso;
        double novopeso;
        int escolha;

        System.out.println("------------------------------");
        System.out.println("Programa de conversão de peso");
        System.out.println("------------------------------");

        System.out.println("1: Converter Kilo para Grama");
        System.out.println("2: Converter Grama para Kilo");
        System.out.println("-----------------------------");


        System.out.print("Escolha uma opção:");
        escolha = sc.nextInt();

        if (escolha == 1) {
            System.out.print("Escolha uma quantidade de peso em kilos: ");
            peso = sc.nextDouble();
            novopeso = peso * 1000;

            System.out.printf("Sua nova quantidade em gramas é igual a : %.2f\n", novopeso);
            System.out.println("-----------------------------");

        }
        else if (escolha == 2) {
            System.out.print("Escolha uma quantidade de peso em gramas: ");
            peso = sc.nextDouble();
            novopeso = peso / 1000;

            System.out.printf("Sua nova quantidade em kilos é igual a : %.2f\n", novopeso);
            System.out.println("-----------------------------");
        }
        else {
            System.out.println("Essa não foi uma escolha valida.");

            System.out.println("-----------------------------");
        }

        sc.close();
    }

}
