package estruturasrepetitivas.parte1;

// Enunciado problema media_idades

/*
Problema "media_idades"

Faça um programa para ler um número indeterminado de dados,
contendo cada um, a idade de um indivíduo.

O último dado, que não entrará nos cálculos, contém um valor
de idade negativa.

Calcular e imprimir a idade média deste grupo de indivíduos.

Se for entrado um valor negativo na primeira vez,
mostrar a mensagem "IMPOSSIVEL CALCULAR".
*/

// fim do enunciado media_idades

import java.util.Scanner;

public class media_idades {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar a idade, a soma e a quantidade
        int idade, soma = 0, quantidade = 0;

        // pedimos para digitar as idades
        System.out.println("Digite as idades:");
        idade = sc.nextInt();

        // enquanto a idade nao for negativa, continuamos recebendo valores
        while (idade >= 0) {

            // somamos a idade digitada
            soma = soma + idade;

            // contamos mais uma pessoa
            quantidade++;

            // pedimos a proxima idade
            idade = sc.nextInt();
        }

        // verificamos se alguma idade foi informada
        if (quantidade == 0) {
            System.out.println("IMPOSSIVEL CALCULAR");
        }

        // se tiver idades, calculamos a media
        else {
            double media = (double) soma / quantidade;

            // mostramos a media com duas casas decimais
            System.out.printf("MEDIA = %.2f%n", media);
        }

        sc.close();
    }
}
