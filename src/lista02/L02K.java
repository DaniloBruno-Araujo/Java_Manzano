/*
 * L02K - Elaborar um programa que efetue a leitura de um determinado valor inteiro, e efetue a sua
 * apresentação, caso o valor não seja maior que três.
 */
package lista02;

import java.util.Scanner;

public class L02K {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite um valor inteiro: ");
        int valor = sc.nextInt();

        if (valor <= 3) {
            System.out.println("Valor: " + valor);
        }

        sc.close();
    }
}
