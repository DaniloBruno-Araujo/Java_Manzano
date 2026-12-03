/*
 * L05G - Apresentar os resultados das potências de 3, variando do expoente 0 até o expoente 15.
 * Deve ser considerado que qualquer número elevado a zero é 1, e elevado a 1 é ele próprio.
 * Observe que neste exercício não pode ser utilizado o operador de exponenciação do portuguol
 * (^). (Utilizando laço para / for)
 */
package lista05;

public class L05G {
    public static void main(String[] args) {
        long potencia = 1;

        for (int expoente = 0; expoente <= 15; expoente++) {
            System.out.println("3^" + expoente + " = " + potencia);
            potencia *= 3;
        }
    }
}
