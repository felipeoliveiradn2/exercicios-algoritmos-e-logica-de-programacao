
package estruturasrepetitivas.parte2;

// Enunciado problema divisao

/*
Problema "divisao" (adaptado de URI 1116)

Ler a quantidade de casos de teste.

Para cada caso, ler dois numeros e calcular a divisao
do primeiro pelo segundo.

Se o denominador for zero, mostrar DIVISAO IMPOSSIVEL.
*/

// fim do enunciado divisao

import java.util.Scanner;

public class Divisao {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar os valores
        int n;
        double numerador, denominador, resultado;

        // perguntamos quantos casos serao realizados
        System.out.print("Quantos casos voce vai digitar? ");
        n = sc.nextInt();

        // repetimos a leitura para cada caso
        for (int i = 0; i < n; i++) {

            // pedimos o numerador e o denominador
            System.out.print("Entre com o numerador: ");
            numerador = sc.nextDouble();

            System.out.print("Entre com o denominador: ");
            denominador = sc.nextDouble();

            // verificamos se e possivel fazer a divisao
            if (denominador == 0) {
                System.out.println("DIVISAO IMPOSSIVEL");
            }
            else {

                // fazemos a divisao dos dois valores
                resultado = numerador / denominador;

                // mostramos o resultado com duas casas decimais
                System.out.printf("DIVISAO = %.2f%n", resultado);
            }
        }

        sc.close();
    }
}
