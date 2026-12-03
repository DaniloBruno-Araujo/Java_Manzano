/*
 * L01B - Ler uma temperatura em graus Fahrenheit e apresentá-la convertida em graus Celsius.
 * A fórmula de conversão é C <- (F - 32) * (5 / 9), sendo F a temperatura em Fahrenheit
 * e C a temperatura em Celsius.
 */
package lista01;

import java.util.Scanner;

public class L01B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em graus Fahrenheit: ");
        double fahrenheit = sc.nextDouble();

        double celsius = (fahrenheit - 32) * (5.0 / 9.0);

        System.out.printf("Temperatura em Celsius: %.2f%n", celsius);

        sc.close();
    }
}
