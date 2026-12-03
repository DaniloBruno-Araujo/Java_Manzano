/*
 * L02G - Efetuar a leitura de quatro números inteiros e apresentar os números que são divisíveis
 * por 2 e 3.
 */
package lista02;

import java.util.Scanner;

public class L02G {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int[] numeros = new int[4];
        for (int i = 0; i < 4; i++) {
            System.out.print("Digite o " + (i + 1) + "º número inteiro: ");
            numeros[i] = sc.nextInt();
        }

        System.out.println("Números divisíveis por 2 e 3:");
        for (int numero : numeros) {
            if (numero % 2 == 0 && numero % 3 == 0) {
                System.out.println(numero);
            }
        }

        sc.close();
    }
}
