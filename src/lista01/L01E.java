/*
 * L01E - Efetuar o cálculo e a apresentação do valor de uma prestação em atraso, utilizando a
 * fórmula PRESTACAO <- VALOR + (VALOR * TAXA / 100) * TEMPO.
 */
package lista01;

import java.util.Scanner;

public class L01E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da prestação: ");
        double valor = sc.nextDouble();

        System.out.print("Digite a taxa de juros (%): ");
        double taxa = sc.nextDouble();

        System.out.print("Digite o tempo de atraso: ");
        double tempo = sc.nextDouble();

        double prestacao = valor + (valor * taxa / 100.0) * tempo;

        System.out.printf("Valor da prestação em atraso: %.2f%n", prestacao);

        sc.close();
    }
}
