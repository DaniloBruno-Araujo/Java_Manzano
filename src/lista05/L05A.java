/*
 * L05A - Apresentar os quadrados dos números inteiros de 15 a 200.
 * (Utilizando laço para / for)
 */
package lista05;

public class L05A {
    public static void main(String[] args) {
        for (int i = 15; i <= 200; i++) {
            System.out.println(i + "^2 = " + (i * i));
        }
    }
}
