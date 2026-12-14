package estruturasrepetitivas.parte1;

// Enunciado problema quadrante

/*
Problema "quadrante" (adaptado de URI 1115)

Ler as coordenadas X e Y de uma quantidade indeterminada de pontos.

Para cada ponto, mostrar o quadrante a que ele pertence:
Q1, Q2, Q3 ou Q4.

O programa deve encerrar quando pelo menos uma das
coordenadas for igual a zero.
*/

// fim do enunciado quadrante

import java.util.Scanner;

public class Quadrante {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar as coordenadas
        int x, y;

        // pedimos as primeiras coordenadas
        System.out.println("Digite os valores das coordenadas X e Y:");
        x = sc.nextInt();
        y = sc.nextInt();

        // enquanto nenhuma coordenada for zero, continuamos
        while (x != 0 && y != 0) {

            // verificamos em qual quadrante o ponto esta
            if (x > 0 && y > 0) {
                System.out.println("QUADRANTE Q1");
            }
            else if (x < 0 && y > 0) {
                System.out.println("QUADRANTE Q2");
            }
            else if (x < 0 && y < 0) {
                System.out.println("QUADRANTE Q3");
            }
            else {
                System.out.println("QUADRANTE Q4");
            }

            // pedimos novas coordenadas
            System.out.println("Digite os valores das coordenadas X e Y:");
            x = sc.nextInt();
            y = sc.nextInt();
        }

        sc.close();
    }
}