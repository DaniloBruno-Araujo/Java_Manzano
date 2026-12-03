/*
 * L04B - Elaborar um programa que apresente no final o somatório dos valores pares existentes
 * na faixa de 1 até 500. (Utilizando laço repita / do...while)
 */
package lista04;

public class L04B {
    public static void main(String[] args) {
        int i = 1;
        int soma = 0;

        do {
            if (i % 2 == 0) {
                soma += i;
            }
            i++;
        } while (i <= 500);

        System.out.println("Somatório dos pares de 1 até 500: " + soma);
    }
}
