/*
 * L03G - Escreva um programa que apresente a série de Fibonacci até o décimo quinto termo. A
 * série de Fibonacci é formada pela sequência: 1, 1, 2, 3, 5, 8, 13, 21, 34, ..., etc. Esta
 * série se caracteriza pela soma de um termo atual com o seu anterior subsequente, para que
 * seja formado o próximo valor da sequência. Portanto começando com os números 1, 1 o próximo
 * termo é 1+1=2, o próximo é 1+2=3, o próximo é 2+3=5, o próximo 3+5=8, etc.
 * (Utilizando laço enquanto / while)
 */
package lista03;

public class L03G {
    public static void main(String[] args) {
        int anterior = 1;
        int atual = 1;
        int termo = 1;

        while (termo <= 15) {
            if (termo <= 2) {
                System.out.println(termo + "º termo: 1");
            } else {
                int proximo = anterior + atual;
                System.out.println(termo + "º termo: " + proximo);
                anterior = atual;
                atual = proximo;
            }
            termo++;
        }
    }
}
