/*
 * L05C - Apresentar o total da soma obtida dos cem primeiros números inteiros
 * (1+2+3+4+...+98+99+100). (Utilizando laço para / for)
 */
package lista05;

public class L05C {
    public static void main(String[] args) {
        int soma = 0;

        for (int i = 1; i <= 100; i++) {
            soma += i;
        }

        System.out.println("Soma dos 100 primeiros números inteiros: " + soma);
    }
}
