/*
 * L02F - Efetuar a leitura de três valores (variáveis A, B e C) e apresentá-los dispostos em
 * ordem crescente.
 */
package lista02;

import java.util.Scanner;

public class L02F {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        double a = sc.nextDouble();
        System.out.print("Digite o valor de B: ");
        double b = sc.nextDouble();
        System.out.print("Digite o valor de C: ");
        double c = sc.nextDouble();

        double temp;
        if (a > b) {
            temp = a;
            a = b;
            b = temp;
        }
        if (a > c) {
            temp = a;
            a = c;
            c = temp;
        }
        if (b > c) {
            temp = b;
            b = c;
            c = temp;
        }

        System.out.println("Ordem crescente: " + a + ", " + b + ", " + c);

        sc.close();
    }
}
