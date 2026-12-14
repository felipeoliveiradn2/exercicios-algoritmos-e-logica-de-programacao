package estruturasrepetitivas.parte2;

// Enunciado problema tabuada estrutura FOR

/*
Problema "tabuada"

Ler um numero inteiro N e mostrar sua tabuada
do 1 ate o 10.
*/

// fim do enunciado tabuada

import java.util.Scanner;

public class Tabuada {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos a variavel para guardar o numero escolhido
        int n;

        // pedimos o numero da tabuada
        System.out.print("Deseja a tabuada para qual valor? ");
        n = sc.nextInt();

        // repetimos a multiplicacao do 1 ate o 10
        for (int i = 1; i <= 10; i++) {

            // multiplicamos o numero escolhido pelo contador
            System.out.println(n + " x " + i + " = " + (n * i));
        }

        sc.close();
    }
}
