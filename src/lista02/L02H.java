/*
 * L02H - Efetuar a leitura de cinco números inteiros e identificar o maior e o menor valores.
 */
package lista02;

import java.util.Scanner;

public class L02H {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o 1º número inteiro: ");
        int primeiro = sc.nextInt();
        int maior = primeiro;
        int menor = primeiro;

        for (int i = 2; i <= 5; i++) {
            System.out.print("Digite o " + i + "º número inteiro: ");
            int valor = sc.nextInt();
            if (valor > maior) {
                maior = valor;
            }
            if (valor < menor) {
                menor = valor;
            }
        }

        System.out.println("Maior valor: " + maior);
        System.out.println("Menor valor: " + menor);

        sc.close();
    }
}
