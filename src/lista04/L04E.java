/*
 * L04E - Elaborar um programa que efetue a leitura de 15 valores numéricos inteiros e no final
 * apresente o total do somatório da fatorial de cada valor lido.
 * (Utilizando laço repita / do...while)
 */
package lista04;

import java.util.Scanner;

public class L04E {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        int contador = 1;
        long somaFatoriais = 0;

        do {
            System.out.print("Digite o " + contador + "º valor inteiro: ");
            int valor = sc.nextInt();

            long fatorial = 1;
            int n = valor;
            if (n > 1) {
                do {
                    fatorial *= n;
                    n--;
                } while (n > 1);
            }

            somaFatoriais += fatorial;
            contador++;
        } while (contador <= 15);

        System.out.println("Somatório dos fatoriais: " + somaFatoriais);

        sc.close();
    }
}
