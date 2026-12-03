/*
 * L03D - Apresentar todos os valores numéricos inteiros ímpares situados na faixa de 0 a 20.
 * Para verificar se o número é ímpar, efetuar dentro da malha a verificação lógica desta condição
 * com a instrução se, perguntando se o número é ímpar; sendo, mostre-o; não sendo, passe para
 * o próximo passo. (Utilizando laço enquanto / while)
 */
package lista03;

public class L03D {
    public static void main(String[] args) {
        int i = 0;

        while (i <= 20) {
            if (i % 2 != 0) {
                System.out.println(i);
            }
            i++;
        }
    }
}
