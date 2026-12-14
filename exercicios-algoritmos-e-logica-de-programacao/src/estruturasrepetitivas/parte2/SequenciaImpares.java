package estruturasrepetitivas;

// Enunciado problema sequencia_impares

/*
Problema "sequencia_impares" (adaptado de URI 1067)

Ler um numero inteiro X.

Mostrar todos os numeros impares de 1 ate X,
um valor por linha.
*/

// fim do enunciado sequencia_impares

import java.util.Scanner;

public class SequenciaImpares {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos a variavel para guardar o valor de X
        int x;

        // pedimos o valor de X
        System.out.print("Digite o valor de X: ");
        x = sc.nextInt();

        // percorremos os numeros de 1 ate X
        for (int i = 1; i <= x; i++) {

            // mostramos apenas os numeros impares
            if (i % 2 != 0) {
                System.out.println(i);
            }
        }

        sc.close();
    }
}
