package estruturasrepetitivas;

// Enunciado problema fatorial

/*
Problema "fatorial" (adaptado de URI 1153)

Ler um numero natural N, com valor maximo de 15.

Calcular e mostrar o fatorial desse numero.
*/

// fim do enunciado fatorial

import java.util.Scanner;

public class Fatorial {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar o numero e o resultado
        int n, fatorial = 1;

        // pedimos o valor de N
        System.out.print("Digite o valor de N: ");
        n = sc.nextInt();

        // repetimos a multiplicacao de 1 ate N
        for (int i = 1; i <= n; i++) {

            // multiplicamos o resultado pelo contador
            fatorial = fatorial * i;
        }

        // mostramos o resultado do fatorial
        System.out.println("FATORIAL = " + fatorial);

        sc.close();
    }
}
