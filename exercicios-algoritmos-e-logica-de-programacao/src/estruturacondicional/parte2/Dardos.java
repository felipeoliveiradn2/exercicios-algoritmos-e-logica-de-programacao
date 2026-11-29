package estruturacondicional.parte2;

// Enunciado problema Dardo

/*Problema "dardo"
Fazer um programa para ler as distâncias de três lançamentos de dardo.
Em seguida, mostrar qual foi a maior distância alcançada.
*/

// fim do enunciado dardo

import java.util.Scanner;

public class Dardos {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // recebe as tres distancias digitadas pelo usuario
        System.out.println("Digite as tres distancias:");

        double distancia1 = sc.nextDouble();
        double distancia2 = sc.nextDouble();
        double distancia3 = sc.nextDouble();

        // comeca considerando a primeira distancia como a maior
        double maiorDistancia = distancia1;

        // compara a segunda distancia com a maior atual
        if (distancia2 > maiorDistancia) {
            maiorDistancia = distancia2;
        }

        // compara a terceira distancia com a maior atual
        if (distancia3 > maiorDistancia) {
            maiorDistancia = distancia3;
        }

        // %.2f mostra o resultado com duas casas decimais
        System.out.printf("MAIOR DISTANCIA = %.2f%n", maiorDistancia);

        sc.close();
    }
}