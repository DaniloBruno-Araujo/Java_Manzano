/*
 * L03F - Elaborar um programa que apresente como resultado o valor de uma potência de uma base
 * qualquer elevada a um expoente qualquer, ou seja, de B^E, em que B é o valor da base e E o
 * valor do expoente. Observe que neste exercício não pode ser utilizado o operador de
 * exponenciação do portuguol (^). (Utilizando laço enquanto / while)
 */
package lista03;

import java.util.Scanner;

public class L03F {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o valor da base (B): ");
        double base = sc.nextDouble();

        System.out.print("Digite o valor do expoente inteiro não negativo (E): ");
        int expoente = sc.nextInt();

        double resultado = 1;
        int i = 0;

        while (i < expoente) {
            resultado *= base;
            i++;
        }

        System.out.println(base + "^" + expoente + " = " + resultado);

        sc.close();
    }
}
