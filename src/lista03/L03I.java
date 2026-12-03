/*
 * L03I - Elaborar um programa que efetue a leitura de 10 valores numéricos e apresente no final
 * o total do somatório e a média aritmética dos valores lidos. (Utilizando laço enquanto / while)
 */
package lista03;

import java.util.Scanner;

public class L03I {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma = 0;
        int i = 1;

        while (i <= 10) {
            System.out.print("Digite o " + i + "º valor: ");
            soma += sc.nextDouble();
            i++;
        }

        double media = soma / 10.0;

        System.out.printf("Somatório: %.2f%n", soma);
        System.out.printf("Média aritmética: %.2f%n", media);

        sc.close();
    }
}
