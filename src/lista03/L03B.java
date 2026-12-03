/*
 * L03B - Apresentar o total da soma obtida dos cem primeiros números inteiros
 * (1+2+3+4+...+98+99+100). (Utilizando laço enquanto / while)
 */
package lista03;

public class L03B {
    public static void main(String[] args) {
        int soma = 0;
        int i = 1;

        while (i <= 100) {
            soma += i;
            i++;
        }

        System.out.println("Soma dos 100 primeiros números inteiros: " + soma);
    }
}
