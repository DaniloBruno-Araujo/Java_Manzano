/*
 * L04I - Elaborar um programa que efetue a leitura de valores positivos inteiros até que um
 * valor negativo seja informado. Ao final devem ser apresentados o maior e o menor valores
 * informados pelo usuário. (Utilizando laço repita / do...while)
 */
package lista04;

import java.util.Scanner;

public class L04I {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int maior = Integer.MIN_VALUE;
        int menor = Integer.MAX_VALUE;
        int quantidade = 0;
        int valor;

        do {
            System.out.print("Digite um valor inteiro positivo (ou negativo para encerrar): ");
            valor = sc.nextInt();
            if (valor >= 0) {
                if (valor > maior) {
                    maior = valor;
                }
                if (valor < menor) {
                    menor = valor;
                }
                quantidade++;
            }
        } while (valor >= 0);

        if (quantidade == 0) {
            System.out.println("Nenhum valor positivo foi informado.");
        } else {
            System.out.println("Maior valor informado: " + maior);
            System.out.println("Menor valor informado: " + menor);
        }

        sc.close();
    }
}
