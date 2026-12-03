/*
 * L02B - Efetuar a leitura de um valor inteiro positivo ou negativo e apresentar o número lido
 * como sendo um valor positivo, ou seja, o programa deverá apresentar o módulo de um número
 * fornecido. Lembre-se de verificar se o número fornecido é menor que zero; sendo, multiplique-o
 * por -1.
 */
package lista02;

import java.util.Scanner;

public class L02B {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um número inteiro: ");
        int numero = sc.nextInt();

        if (numero < 0) {
            numero = numero * -1;
        }

        System.out.println("Módulo do número: " + numero);

        sc.close();
    }
}
