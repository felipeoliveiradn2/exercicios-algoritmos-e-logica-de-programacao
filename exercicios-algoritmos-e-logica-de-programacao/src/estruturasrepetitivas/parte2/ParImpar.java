package estruturasrepetitivas;

// Enunciado problema par_impar

/*
Problema "par_impar" (adaptado de URI 1074)

Ler a quantidade de numeros que serao digitados.

Para cada numero, informar se ele e PAR ou IMPAR
e POSITIVO ou NEGATIVO.

Se o numero for zero, mostrar apenas NULO.
*/

// fim do enunciado par_impar

import java.util.Scanner;

public class ParImpar {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar a quantidade e o numero
        int n, x;

        // perguntamos quantos numeros serao digitados
        System.out.print("Quantos numeros voce vai digitar? ");
        n = sc.nextInt();

        // repetimos a leitura conforme a quantidade informada
        for (int i = 0; i < n; i++) {

            // pedimos um numero inteiro
            System.out.print("Digite um numero: ");
            x = sc.nextInt();

            // primeiro verificamos se o numero e zero
            if (x == 0) {
                System.out.println("NULO");
            }

            // se nao for zero, verificamos se e par ou impar
            else {

                if (x % 2 == 0) {
                    System.out.print("PAR ");
                }
                else {
                    System.out.print("IMPAR ");
                }

                // agora verificamos se o numero e positivo ou negativo
                if (x > 0) {
                    System.out.println("POSITIVO");
                }
                else {
                    System.out.println("NEGATIVO");
                }
            }
        }

        sc.close();
    }
}
