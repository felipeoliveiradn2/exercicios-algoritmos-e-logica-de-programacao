package estruturasrepetitivas.parte2;

// Enunciado problema dentro_fora

/*
Problema "dentro_fora" (adaptado de URI 1072)

Ler um numero inteiro N que representa a quantidade
de numeros que serao digitados.

Contar quantos valores estao dentro do intervalo
de 10 ate 20 e quantos estao fora.
*/

// fim do enunciado dentro_fora

import java.util.Scanner;

public class DentroFora {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar a quantidade e os contadores
        int n, x, dentro = 0, fora = 0;

        // perguntamos quantos numeros serao digitados
        System.out.print("Quantos numeros voce vai digitar? ");
        n = sc.nextInt();

        // repetimos a leitura de acordo com a quantidade informada
        for (int i = 0; i < n; i++) {

            // pedimos um numero
            System.out.print("Digite um numero: ");
            x = sc.nextInt();

            // verificamos se o numero esta dentro do intervalo
            if (x >= 10 && x <= 20) {
                dentro++;
            }

            // se nao estiver, contamos como fora
            else {
                fora++;
            }
        }

        // mostramos a quantidade encontrada em cada grupo
        System.out.println(dentro + " DENTRO");
        System.out.println(fora + " FORA");

        sc.close();
    }
}
