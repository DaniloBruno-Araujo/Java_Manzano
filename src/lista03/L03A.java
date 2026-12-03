/*
 * L03A - Apresentar os resultados de uma tabuada de multiplicar (de 1 até 10) de um número
 * qualquer. (Utilizando laço enquanto / while)
 */
package lista03;

import java.util.Scanner;

public class L03A {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número para ver a tabuada: ");
        int numero = sc.nextInt();

        int i = 1;
        while (i <= 10) {
            System.out.println(numero + " x " + i + " = " + (numero * i));
            i++;
        }

        sc.close();
    }
}
