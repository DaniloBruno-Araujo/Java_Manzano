/*
 * L05D - Elaborar um programa que apresente no final o somatório dos valores pares existentes
 * na faixa de 1 até 500. (Utilizando laço para / for)
 */
package lista05;

public class L05D {
    public static void main(String[] args) {
        int soma = 0;

        for (int i = 1; i <= 500; i++) {
            if (i % 2 == 0) {
                soma += i;
            }
        }

        System.out.println("Somatório dos pares de 1 até 500: " + soma);
    }
}
