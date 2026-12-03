/*
 * L03J - Elaborar um programa que apresente os resultados da soma e da média aritmética dos
 * valores pares situados na faixa numérica de 50 a 70. (Utilizando laço enquanto / while)
 */
package lista03;

public class L03J {
    public static void main(String[] args) {
        int i = 50;
        int soma = 0;
        int quantidade = 0;

        while (i <= 70) {
            if (i % 2 == 0) {
                soma += i;
                quantidade++;
            }
            i++;
        }

        double media = (double) soma / quantidade;

        System.out.println("Soma dos pares de 50 a 70: " + soma);
        System.out.printf("Média aritmética: %.2f%n", media);
    }
}
