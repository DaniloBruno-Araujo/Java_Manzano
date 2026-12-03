/*
 * L05J - Elaborar um programa que apresente os valores de conversão de graus Celsius em
 * Fahrenheit, de 10 em 10 graus, iniciando a contagem em 10 graus Celsius e finalizando em 100
 * graus Celsius. O programa deve apresentar os valores das duas temperaturas. A fórmula de
 * conversão é F = (9 * C + 160) / 5, sendo F a temperatura em Fahrenheit e C a temperatura em
 * Celsius. (Utilizando laço para / for)
 */
package lista05;

public class L05J {
    public static void main(String[] args) {
        for (int celsius = 10; celsius <= 100; celsius += 10) {
            double fahrenheit = (9.0 * celsius + 160.0) / 5.0;
            System.out.printf("%d °C = %.2f °F%n", celsius, fahrenheit);
        }
    }
}
