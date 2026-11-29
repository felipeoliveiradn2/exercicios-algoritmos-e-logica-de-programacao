package estruturacondicional.parte2;

// Enunciado problema Coordenadas

/*Problema "coordenadas"
Fazer um programa para ler as coordenadas X e Y de um ponto no plano.
Em seguida, determinar em qual quadrante o ponto está localizado.

Caso o ponto esteja na origem ou sobre um dos eixos, mostrar
"Origem", "Eixo X" ou "Eixo Y", conforme a situação.
*/

// fim do enunciado coordenadas

import java.util.Scanner;

public class Coordenadas {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // recebe as coordenadas X e Y do ponto
        System.out.print("Valor de X: ");
        double x = sc.nextDouble();

        System.out.print("Valor de Y: ");
        double y = sc.nextDouble();

        // verifica se o ponto esta na origem
        if (x == 0 && y == 0) {
            System.out.println("Origem");

            // verifica se o ponto esta sobre o eixo X
        } else if (y == 0) {
            System.out.println("Eixo X");

            // verifica se o ponto esta sobre o eixo Y
        } else if (x == 0) {
            System.out.println("Eixo Y");

            // verifica se o ponto esta no primeiro quadrante
        } else if (x > 0 && y > 0) {
            System.out.println("Q1");

            // verifica se o ponto esta no segundo quadrante
        } else if (x < 0 && y > 0) {
            System.out.println("Q2");

            // verifica se o ponto esta no terceiro quadrante
        } else if (x < 0 && y < 0) {
            System.out.println("Q3");

            // se nenhuma condicao anterior for verdadeira, esta no quarto quadrante
        } else {
            System.out.println("Q4");
        }

        sc.close();
    }
}