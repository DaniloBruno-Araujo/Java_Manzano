/*
 * L03L - Elaborar um programa que efetue a leitura de valores positivos inteiros até que um
 * valor negativo seja informado. Ao final devem ser apresentados o maior e o menor valores
 * informados pelo usuário. (Utilizando laço enquanto / while)
 */
package lista03;

import java.util.Scanner;

public class L03L {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um valor inteiro positivo (ou negativo para encerrar): ");
        int valor = sc.nextInt();

        if (valor < 0) {
            System.out.println("Nenhum valor positivo foi informado.");
        } else {
            int maior = valor;
            int menor = valor;

            while (valor >= 0) {
                if (valor > maior) {
                    maior = valor;
                }
                if (valor < menor) {
                    menor = valor;
                }
                System.out.print("Digite outro valor inteiro positivo (ou negativo para encerrar): ");
                valor = sc.nextInt();
            }

            System.out.println("Maior valor informado: " + maior);
            System.out.println("Menor valor informado: " + menor);
        }

        sc.close();
    }
}
