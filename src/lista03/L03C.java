/*
 * L03C - Elaborar um programa que apresente no final o somatório dos valores pares existentes na
 * faixa de 1 até 500. (Utilizando laço enquanto / while)
 */
package lista03;

public class L03C {
    public static void main(String[] args) {
        int soma = 0;
        int i = 1;

        while (i <= 500) {
            if (i % 2 == 0) {
                soma += i;
            }
            i++;
        }

        System.out.println("Somatório dos pares de 1 até 500: " + soma);
    }
}
