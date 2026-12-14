
package estruturasrepetitivas.parte1;

// Enunciado problema validacao_de_nota

/*
Problema "validacao_de_nota" (adaptado de URI 1117)

Ler duas notas de um aluno e calcular a media semestral.

As notas precisam estar entre 0 e 10.
Cada nota deve ser validada separadamente.
*/

// fim do enunciado validacao_de_nota

import java.util.Scanner;

public class ValidacaoDeNota {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar as duas notas
        double nota1, nota2, media;

        // pedimos a primeira nota
        System.out.print("Digite a primeira nota: ");
        nota1 = sc.nextDouble();

        // enquanto a primeira nota estiver fora do intervalo, pedimos novamente
        while (nota1 < 0 || nota1 > 10) {
            System.out.print("Valor invalido! Tente novamente: ");
            nota1 = sc.nextDouble();
        }

        // pedimos a segunda nota
        System.out.print("Digite a segunda nota: ");
        nota2 = sc.nextDouble();

        // fazemos a mesma verificacao para a segunda nota
        while (nota2 < 0 || nota2 > 10) {
            System.out.print("Valor invalido! Tente novamente: ");
            nota2 = sc.nextDouble();
        }

        // calculamos a media das duas notas
        media = (nota1 + nota2) / 2.0;

        // mostramos o resultado com duas casas decimais
        System.out.printf("MEDIA = %.2f%n", media);

        sc.close();
    }
}
