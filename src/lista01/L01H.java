/*
 * L01H - Elaborar um programa que calcule e apresente o volume de uma caixa retangular, por meio
 * da fórmula VOLUME <- COMPRIMENTO * LARGURA * ALTURA.
 */
package lista01;

import java.util.Scanner;

public class L01H {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o comprimento da caixa: ");
        double comprimento = sc.nextDouble();

        System.out.print("Digite a largura da caixa: ");
        double largura = sc.nextDouble();

        System.out.print("Digite a altura da caixa: ");
        double altura = sc.nextDouble();

        double volume = comprimento * largura * altura;

        System.out.printf("Volume da caixa retangular: %.2f%n", volume);

        sc.close();
    }
}
