/*
 * L04G - Elaborar um programa que apresente como resultado o valor do fatorial dos valores
 * ímpares situados na faixa numérica de 1 a 10. (Utilizando laço repita / do...while)
 */
package lista04;

public class L04G {
    public static void main(String[] args) {
        int i = 1;

        do {
            if (i % 2 != 0) {
                long fatorial = 1;
                int n = i;
                do {
                    fatorial *= n;
                    n--;
                } while (n >= 1);
                System.out.println(i + "! = " + fatorial);
            }
            i++;
        } while (i <= 10);
    }
}
