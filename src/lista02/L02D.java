/*
 * L02D - Ler quatro valores referentes a quatro notas escolares de um aluno e imprimir uma
 * mensagem dizendo que o aluno foi aprovado, se o valor da média escolar for maior ou igual a 7.
 * Se o valor da média for menor que 7, solicitar a nota de exame, somar com o valor da média e
 * obter nova média. Se a nova média for maior ou igual a 5, apresentar uma mensagem dizendo que
 * o aluno foi aprovado em exame. Se o aluno não foi aprovado, indicar uma mensagem informando
 * esta condição. Apresentar com as mensagens o valor da média do aluno, para qualquer condição.
 */
package lista02;

import java.util.Scanner;

public class L02D {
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

        if (media >= 7.0) {
            System.out.printf("Aluno aprovado! Média: %.2f%n", media);
        } else {
            System.out.print("Digite a nota do exame: ");
            double exame = sc.nextDouble();
            double novaMedia = (media + exame) / 2.0;

            if (novaMedia >= 5.0) {
                System.out.printf("Aluno aprovado em exame! Média: %.2f%n", novaMedia);
            } else {
                System.out.printf("Aluno não aprovado. Média: %.2f%n", novaMedia);
            }
        }

        sc.close();
    }
}
