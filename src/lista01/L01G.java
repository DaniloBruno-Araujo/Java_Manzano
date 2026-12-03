/*
 * L01G - Ler quatro números inteiros e apresentar o resultado da adição e multiplicação, baseando-se
 * na utilização do conceito da propriedade distributiva. Ou seja, se forem lidas as variáveis A, B,
 * C e D, devem ser somadas e multiplicadas A com B, A com C e A com D. Depois B com C, B com D e
 * por fim C com D. Perceba que será necessário efetuar seis operações de adição e seis operações
 * de multiplicação e apresentar doze resultados de saída.
 */
package lista01;

import java.util.Scanner;

public class L01G {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        int a = sc.nextInt();
        System.out.print("Digite o valor de B: ");
        int b = sc.nextInt();
        System.out.print("Digite o valor de C: ");
        int c = sc.nextInt();
        System.out.print("Digite o valor de D: ");
        int d = sc.nextInt();

        System.out.println("A + B = " + (a + b));
        System.out.println("A * B = " + (a * b));
        System.out.println("A + C = " + (a + c));
        System.out.println("A * C = " + (a * c));
        System.out.println("A + D = " + (a + d));
        System.out.println("A * D = " + (a * d));
        System.out.println("B + C = " + (b + c));
        System.out.println("B * C = " + (b * c));
        System.out.println("B + D = " + (b + d));
        System.out.println("B * D = " + (b * d));
        System.out.println("C + D = " + (c + d));
        System.out.println("C * D = " + (c * d));

        sc.close();
    }
}
