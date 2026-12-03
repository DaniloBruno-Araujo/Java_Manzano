/*
 * L01A - Ler uma temperatura em graus Celsius e apresentá-la convertida em graus Fahrenheit.
 * A fórmula de conversão é F <- (9 * C + 160) / 5, sendo F a temperatura em Fahrenheit
 * e C a temperatura em Celsius.
 */
package lista01;

import java.util.Scanner;

public class L01A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a temperatura em graus Celsius: ");
        double celsius = sc.nextDouble();

        double fahrenheit = (9 * celsius + 160) / 5.0;

        System.out.printf("Temperatura em Fahrenheit: %.2f%n", fahrenheit);

        sc.close();
    }
}
