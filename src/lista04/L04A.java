/*
 * L04A - Apresentar os quadrados dos números inteiros de 15 a 200.
 * (Utilizando laço repita / do...while)
 */
package lista04;

public class L04A {
    public static void main(String[] args) {
        int i = 15;

        do {
            System.out.println(i + "^2 = " + (i * i));
            i++;
        } while (i <= 200);
    }
}
