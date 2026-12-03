/*
 * L01F - Ler dois valores (inteiros, reais ou caracteres) para as variáveis A e B, e efetuar a
 * troca dos valores de forma que a variável A passe a possuir o valor da variável B e a variável
 * B passe a possuir o valor da variável A. Apresentar os valores trocados.
 */
package lista01;

import java.util.Scanner;

public class L01F {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        String a = sc.nextLine();

        System.out.print("Digite o valor de B: ");
        String b = sc.nextLine();

        String temp = a;
        a = b;
        b = temp;

        System.out.println("Valor de A após a troca: " + a);
        System.out.println("Valor de B após a troca: " + b);

        sc.close();
    }
}
