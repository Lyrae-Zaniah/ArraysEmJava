package Arrays;

import java.util.Locale;
import java.util.Scanner;

public class DesafioArrays {
    public static void main(String[] args) {
        Scanner entrada = new Scanner(System.in);

        System.out.println("Quantas notas deseja digitar: ");
        int notasAdicionar = entrada.nextInt();

        double[] notas = new double[notasAdicionar];

        System.out.println("Adicionar " + notasAdicionar + " notas:");

        for (int i = 0; i < notasAdicionar; i++) {
            System.out.println("Nota " + (i + 1) + ": ");
            notas[i] = entrada.nextDouble();
        }
        double soma = 0;
        for (double nota: notas) {
            soma += nota;
        }

        double media = soma / notasAdicionar;

        System.out.println("\nSoma das notas: " + soma);
        System.out.println("Média das notas: " + media);

        entrada.close();
    }
}
