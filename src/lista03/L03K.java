/*
 * L03K - Elaborar um programa que possibilite calcular a área total de uma residência (sala,
 * cozinha, banheiro, quartos, área de serviço, quintal, garagem, etc.). O programa deve solicitar
 * a entrada do nome, a largura e o comprimento de um determinado cômodo. Em seguida, deve
 * apresentar a área do cômodo lido e também uma mensagem solicitando do usuário a confirmação
 * de continuar calculando novos cômodos. Caso o usuário responda "NAO", o programa deve apresentar
 * o valor total acumulado da área residencial. (Utilizando laço enquanto / while)
 */
package lista03;

import java.util.Scanner;

public class L03K {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double areaTotal = 0;
        String resposta = "SIM";

        while (!resposta.equalsIgnoreCase("NAO")) {
            System.out.print("Digite o nome do cômodo: ");
            String comodo = sc.nextLine();

            System.out.print("Digite a largura do cômodo (m): ");
            double largura = sc.nextDouble();

            System.out.print("Digite o comprimento do cômodo (m): ");
            double comprimento = sc.nextDouble();
            sc.nextLine();

            double areaComodo = largura * comprimento;
            areaTotal += areaComodo;

            System.out.printf("Área do cômodo %s: %.2f m²%n", comodo, areaComodo);

            System.out.print("Deseja continuar calculando novos cômodos? (SIM/NAO): ");
            resposta = sc.nextLine().trim();
        }

        System.out.printf("Área total acumulada da residência: %.2f m²%n", areaTotal);

        sc.close();
    }
}
