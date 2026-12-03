/*
 * L04J - Elaborar um programa que apresente o resultado inteiro da divisão de dois números
 * quaisquer. Para a elaboração do programa, não utilizar em hipótese alguma o conceito do
 * operador aritmético DIV. A solução deve ser alcançada com a utilização de looping. Ou seja,
 * o programa deve apresentar como resultado (quociente) quantas vezes o divisor cabe no dividendo.
 * (Utilizando laço repita / do...while)
 */
package lista04;

import java.util.Scanner;

public class L04J {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        System.out.print("Digite o dividendo (inteiro não negativo): ");
        int dividendo = sc.nextInt();

        System.out.print("Digite o divisor (inteiro positivo): ");
        int divisor = sc.nextInt();

        if (divisor <= 0 || dividendo < 0) {
            System.out.println("Informe dividendo >= 0 e divisor > 0.");
        } else {
            int quociente = 0;
            int resto = dividendo;

            if (resto >= divisor) {
                do {
                    resto -= divisor;
                    quociente++;
                } while (resto >= divisor);
            }

            System.out.println("Quociente inteiro da divisão: " + quociente);
        }

        sc.close();
    }
}
