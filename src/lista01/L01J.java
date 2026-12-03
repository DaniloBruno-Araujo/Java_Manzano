/*
 * L01J - Elaborar um programa que efetue a apresentação do valor da conversão em real de um valor
 * lido em dólar. O programa deve solicitar o valor da cotação do dólar e também a quantidade de
 * dólares disponível com o usuário, para que seja apresentado o valor em moeda brasileira.
 */
package lista01;

import java.util.Scanner;

public class L01J {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a cotação do dólar (em R$): ");
        double cotacao = sc.nextDouble();

        System.out.print("Digite a quantidade de dólares (US$): ");
        double dolares = sc.nextDouble();

        double reais = dolares * cotacao;

        System.out.printf("Valor em reais: R$ %.2f%n", reais);

        sc.close();
    }
}
