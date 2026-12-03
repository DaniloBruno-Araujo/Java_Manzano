/*
 * L05K - Elaborar um programa que apresente como resultado o valor do fatorial dos valores
 * ímpares situados na faixa numérica de 1 a 10. (Utilizando laço para / for)
 */
package lista05;

public class L05K {
    public static void main(String[] args) {
        for (int i = 1; i <= 10; i++) {
            if (i % 2 != 0) {
                long fatorial = 1;
                for (int n = 1; n <= i; n++) {
                    fatorial *= n;
                }
                System.out.println(i + "! = " + fatorial);
            }
        }
    }
}
