/*
 * L02L - Elaborar um programa que efetue a leitura do nome e do sexo de uma pessoa, apresentando
 * com saída uma das seguintes mensagens: "Ilmo Sr.", se o sexo informado como masculino, ou a
 * mensagem "Ilma Sra.", para o sexo informado como feminino. Apresente também junto da mensagem
 * de saudação o nome previamente informado.
 */
package lista02;

import java.util.Scanner;

public class L02L {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o nome: ");
        String nome = sc.nextLine();

        System.out.print("Digite o sexo (M/F): ");
        String sexo = sc.nextLine().trim().toUpperCase();

        if (sexo.equals("M") || sexo.equals("MASCULINO")) {
            System.out.println("Ilmo Sr. " + nome);
        } else if (sexo.equals("F") || sexo.equals("FEMININO")) {
            System.out.println("Ilma Sra. " + nome);
        } else {
            System.out.println("Sexo inválido informado para " + nome);
        }

        sc.close();
    }
}
