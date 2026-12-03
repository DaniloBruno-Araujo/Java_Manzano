/*
 * L01D - Efetuar o cálculo da quantidade de litros de combustível gasta em uma viagem, utilizando
 * um automóvel que faz 12 Km por litro. Para obter o cálculo, o usuário deve fornecer o tempo
 * gasto (TEMPO) e a velocidade média (VELOCIDADE) durante a viagem. Desta forma, será possível
 * obter a distância percorrida com a fórmula DISTANCIA <- TEMPO * VELOCIDADE. Possuindo o valor
 * da distância, basta calcular a quantidade de litros de combustível utilizada na viagem com a
 * fórmula LITROS_USADOS <- DISTANCIA / 12. Ao final, o programa deve apresentar os valores da
 * velocidade média (VELOCIDADE), tempo gasto na viagem (TEMPO), a distância percorrida
 * (DISTANCIA) e a quantidade de litros (LITROS_USADOS) utilizada na viagem.
 */
package lista01;

import java.util.Scanner;

public class L01D {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o tempo gasto na viagem (em horas): ");
        double tempo = sc.nextDouble();

        System.out.print("Digite a velocidade média (em Km/h): ");
        double velocidade = sc.nextDouble();

        double distancia = tempo * velocidade;
        double litrosUsados = distancia / 12.0;

        System.out.printf("Velocidade média: %.2f Km/h%n", velocidade);
        System.out.printf("Tempo gasto: %.2f h%n", tempo);
        System.out.printf("Distância percorrida: %.2f Km%n", distancia);
        System.out.printf("Litros utilizados: %.2f L%n", litrosUsados);

        sc.close();
    }
}
