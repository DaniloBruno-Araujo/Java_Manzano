/*
 * L01K - Elaborar um programa que efetue a apresentação do valor da conversão em dólar de um valor
 * lido em real. O programa deve solicitar o valor da cotação do dólar e também a quantidade de
 * reais disponível com o usuário, para que seja apresentado o valor em moeda americana.
 */
package lista01;

import java.util.Scanner;

public class L01K {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a cotação do dólar (em R$): ");
        double cotacao = sc.nextDouble();

        System.out.print("Digite a quantidade de reais (R$): ");
        double reais = sc.nextDouble();

        double dolares = reais / cotacao;

        System.out.printf("Valor em dólares: US$ %.2f%n", dolares);

        sc.close();
    }
}
