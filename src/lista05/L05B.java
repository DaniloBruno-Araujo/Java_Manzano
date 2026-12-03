/*
 * L05B - Apresentar os resultados de uma tabuada de multiplicar (de 1 até 10) de um número
 * qualquer. (Utilizando laço para / for)
 */
package lista05;

import java.util.Scanner;

public class L05B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número para ver a tabuada: ");
        int numero = sc.nextInt();

        for (int i = 1; i <= 10; i++) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
        }

        sc.close();
    }
}
