/*
 * L01C - Calcular e apresentar o valor do volume de uma lata de óleo, utilizando a fórmula:
 * Volume <- pi * Raio^2 * Altura.
 */
package lista01;

import java.util.Scanner;

public class L01C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o raio da lata de óleo: ");
        double raio = sc.nextDouble();

        System.out.print("Digite a altura da lata de óleo: ");
        double altura = sc.nextDouble();

        double volume = Math.PI * raio * raio * altura;

        System.out.printf("Volume da lata de óleo: %.2f%n", volume);

        sc.close();
    }
}
