/*
 * L01L - Elaborar um programa que efetue a leitura de três valores (A, B e C) e apresente como
 * resultado final a soma dos quadrados dos três valores lidos.
 */
package lista01;

import java.util.Scanner;

public class L01L {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        double a = sc.nextDouble();
        System.out.print("Digite o valor de B: ");
        double b = sc.nextDouble();
        System.out.print("Digite o valor de C: ");
        double c = sc.nextDouble();

        double somaQuadrados = (a * a) + (b * b) + (c * c);

        System.out.printf("Soma dos quadrados: %.2f%n", somaQuadrados);

        sc.close();
    }
}
