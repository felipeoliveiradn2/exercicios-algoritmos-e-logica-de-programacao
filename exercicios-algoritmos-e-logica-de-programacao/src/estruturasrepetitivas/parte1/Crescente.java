package estruturasrepetitivas.parte1;

// Enunciado problema crescente

/*
Problema "crescente" (adaptado de URI 1113)

Leia uma quantidade indeterminada de duplas de valores inteiros X e Y.
Escreva para cada X e Y uma mensagem que indique se estes valores
foram digitados em ordem crescente ou decrescente.

O programa deve finalizar quando forem digitados dois valores iguais.
*/

// fim do enunciado crescente

import java.util.Scanner;

public class Crescente {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos duas variaveis para guardar os numeros digitados
        int x, y;

        // pedimos para digitar os dois primeiros numeros
        System.out.println("Digite dois numeros:");
        x = sc.nextInt();
        y = sc.nextInt();

        // enquanto os dois numeros forem diferentes, continuamos repetindo
        while (x != y) {

            // aqui vemos se o primeiro numero e menor que o segundo
            if (x < y) {
                System.out.println("CRESCENTE!");
            }

            // se nao for menor, significa que esta em ordem decrescente
            else {
                System.out.println("DECRESCENTE!");
            }

            // pedimos para digitar mais dois numeros
            System.out.println("Digite outros dois numeros:");
            x = sc.nextInt();
            y = sc.nextInt();
        }

        // fechamos o Scanner quando o programa terminar
        sc.close();
    }
}
