
package estruturasrepetitivas.parte1;

// Enunciado problema pares_consecutivos

/*
Problema "pares_consecutivos" (adaptado de URI 1159)

Ler valores inteiros ate que seja digitado zero.

Para cada valor, calcular a soma dos cinco numeros pares
consecutivos, começando pelo proprio numero se ele for par.
*/

// fim do enunciado pares_consecutivos

import java.util.Scanner;

public class ParesConsecutivos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar o numero e a soma
        int x, soma;

        // pedimos o primeiro numero
        System.out.print("Digite um numero inteiro: ");
        x = sc.nextInt();

        // enquanto o numero for diferente de zero, continuamos
        while (x != 0) {

            // comecamos a soma do zero
            soma = 0;

            // se o numero for impar, avancamos para o proximo par
            if (x % 2 != 0) {
                x++;
            }

            // somamos os cinco numeros pares consecutivos
            for (int i = 0; i < 5; i++) {
                soma = soma + x;
                x = x + 2;
            }

            // mostramos o resultado
            System.out.println("SOMA = " + soma);

            // pedimos outro numero
            System.out.print("Digite um numero inteiro: ");
            x = sc.nextInt();
        }

        sc.close();
    }
}
