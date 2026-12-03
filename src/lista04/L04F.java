/*
 * L04F - Elaborar um programa que efetue a leitura sucessiva de valores numéricos e apresente
 * no final o total do somatório, a média aritmética e o total de valores lidos. O programa deve
 * fazer as leituras dos valores enquanto o usuário estiver fornecendo valores positivos. Ou seja,
 * o programa deve parar quando o usuário fornecer um valor negativo. Não se esqueça que o
 * usuário pode entrar como primeiro número um número negativo, portanto, cuidado com a divisão
 * por zero no cálculo da média. (Utilizando laço repita / do...while)
 */
package lista04;

import java.util.Scanner;

public class L04F {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        double soma = 0;
        int totalLidos = 0;
        double valor;

        do {
            System.out.print("Digite um valor numérico (negativo para encerrar): ");
            valor = sc.nextDouble();
            if (valor >= 0) {
                soma += valor;
                totalLidos++;
            }
        } while (valor >= 0);

        if (totalLidos == 0) {
            System.out.println("Nenhum valor positivo foi informado.");
        } else {
            double media = soma / totalLidos;
            System.out.printf("Total do somatório: %.2f%n", soma);
            System.out.printf("Média aritmética: %.2f%n", media);
            System.out.println("Total de valores lidos: " + totalLidos);
        }

        sc.close();
    }
}
