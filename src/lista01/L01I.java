/*
 * L01I - Ler dois inteiros (variáveis A e B) e imprimir o resultado do quadrado da diferença do
 * primeiro valor pelo segundo.
 */
package lista01;

import java.util.Scanner;

public class L01I {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor de A: ");
        int a = sc.nextInt();

        System.out.print("Digite o valor de B: ");
        int b = sc.nextInt();

        int diferenca = a - b;
        int resultado = diferenca * diferenca;

        System.out.println("Quadrado da diferença (A - B)^2: " + resultado);

        sc.close();
    }
}
