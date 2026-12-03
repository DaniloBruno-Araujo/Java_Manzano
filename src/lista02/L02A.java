/*
 * L02A - Ler dois valores numéricos inteiros e apresentar o resultado da diferença do maior
 * pelo menor valor.
 */
package lista02;

import java.util.Scanner;

public class L02A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o primeiro número inteiro: ");
        int a = sc.nextInt();

        System.out.print("Digite o segundo número inteiro: ");
        int b = sc.nextInt();

        int diferenca = (a > b) ? (a - b) : (b - a);

        System.out.println("Diferença do maior pelo menor: " + diferenca);

        sc.close();
    }
}
