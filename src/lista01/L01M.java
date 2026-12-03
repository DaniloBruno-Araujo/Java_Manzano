/*
 * L01M - Elaborar um programa que efetue a leitura de três valores (A, B e C) e apresente como
 * resultado final o quadrado da soma dos três valores lidos.
 */
package lista01;

import java.util.Scanner;

public class L01M {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        double a = sc.nextDouble();
        System.out.print("Digite o valor de B: ");
        double b = sc.nextDouble();
        System.out.print("Digite o valor de C: ");
        double c = sc.nextDouble();

        double soma = a + b + c;
        double quadradoSoma = soma * soma;

        System.out.printf("Quadrado da soma: %.2f%n", quadradoSoma);

        sc.close();
    }
}
