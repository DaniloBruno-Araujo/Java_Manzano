/*
 * L02C - Ler quatro valores referentes a quatro notas escolares de um aluno e imprimir uma
 * mensagem dizendo que o aluno foi aprovado, se o valor da média escolar for maior ou igual a 5.
 * Se o aluno não foi aprovado, indicar uma mensagem informando esta condição. Apresentar junto
 * das mensagens o valor da média do aluno para qualquer condição.
 */
package lista02;

import java.util.Scanner;

public class L02C {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite a 1ª nota: ");
        double n1 = sc.nextDouble();
        System.out.print("Digite a 2ª nota: ");
        double n2 = sc.nextDouble();
        System.out.print("Digite a 3ª nota: ");
        double n3 = sc.nextDouble();
        System.out.print("Digite a 4ª nota: ");
        double n4 = sc.nextDouble();

        double media = (n1 + n2 + n3 + n4) / 4.0;

        if (media >= 5.0) {
            System.out.printf("Aluno aprovado! Média: %.2f%n", media);
        } else {
            System.out.printf("Aluno não aprovado. Média: %.2f%n", media);
        }

        sc.close();
    }
}
