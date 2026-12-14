package estruturasrepetitivas;

// Enunciado problema soma_impares

/*
Problema "soma_impares" (adaptado de URI 1071)

Ler dois numeros inteiros, em qualquer ordem.

Calcular e mostrar a soma de todos os numeros impares
que estao entre eles, sem incluir os valores digitados.
*/

// fim do enunciado soma_impares

import java.util.Scanner;

public class SomaImpares {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar os numeros e a soma
        int x, y, soma = 0;

        // pedimos os dois numeros
        System.out.println("Digite dois numeros:");
        x = sc.nextInt();
        y = sc.nextInt();

        // verificamos qual numero e menor para organizar o intervalo
        if (x > y) {
            int troca = x;
            x = y;
            y = troca;
        }

        // percorremos os numeros que estao entre X e Y
        for (int i = x + 1; i < y; i++) {

            // verificamos se o numero e impar
            if (i % 2 != 0) {
                soma = soma + i;
            }
        }

        // mostramos a soma dos impares encontrados
        System.out.println("SOMA DOS IMPARES = " + soma);

        sc.close();
    }
}
