package estruturasrepetitivas.parte2;

// Enunciado problema media_ponderada

/*
Problema "media_ponderada" (adaptado de URI 1079)

Ler a quantidade de casos de teste.

Cada caso possui tres valores reais.
O primeiro tem peso 2, o segundo peso 3 e o terceiro peso 5.

Calcular a media ponderada de cada caso.
*/

// fim do enunciado media_ponderada

import java.util.Scanner;

public class MediaPonderada {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar a quantidade e os valores
        int n;
        double nota1, nota2, nota3, media;

        // perguntamos quantos casos serao calculados
        System.out.print("Quantos casos voce vai digitar? ");
        n = sc.nextInt();

        // repetimos o calculo para cada caso
        for (int i = 0; i < n; i++) {

            // pedimos os tres valores
            System.out.println("Digite tres numeros:");
            nota1 = sc.nextDouble();
            nota2 = sc.nextDouble();
            nota3 = sc.nextDouble();

            // calculamos a media considerando o peso de cada nota
            media = (nota1 * 2 + nota2 * 3 + nota3 * 5) / 10.0;

            // mostramos o resultado com uma casa decimal
            System.out.printf("MEDIA = %.1f%n", media);
        }

        sc.close();
    }
}
