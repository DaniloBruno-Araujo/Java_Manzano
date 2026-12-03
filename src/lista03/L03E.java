/*
 * L03E - Apresentar os resultados das potências de 3, variando do expoente 0 até o expoente 15.
 * Deve ser considerado que qualquer número elevado a zero é 1, e elevado a 1 é ele próprio.
 * Observe que neste exercício não pode ser utilizado o operador de exponenciação do portuguol
 * (^). (Utilizando laço enquanto / while)
 */
package lista03;

public class L03E {
    public static void main(String[] args) {
        int expoente = 0;
        long potencia = 1;

        while (expoente <= 15) {
            System.out.println("3^" + expoente + " = " + potencia);
            potencia *= 3;
            expoente++;
        }
    }
}
