package estruturacondicional.parte2;

// Enunciado problema Temperatura

/*Problema "temperatura"
Fazer um programa para ler uma temperatura e a escala de medida
(C para Celsius ou F para Fahrenheit). Em seguida, converter a
temperatura para a outra escala e mostrar o resultado.
*/

// fim do enunciado temperatura

import java.util.Scanner;

public class Temperatura {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // pergunta em qual escala a temperatura sera informada
        System.out.print("Voce vai digitar a temperatura em qual escala (C/F)? ");
        char escala = sc.next().charAt(0);

        // transforma a letra em maiuscula para facilitar a comparacao escxala = Character.toUpperCase(escala);
        escala = Character.toUpperCase(escala);

        // verifica se a escala escolhida foi Fahrenheit
        if (escala == 'F') {

            System.out.print("Digite a temperatura em Fahrenheit: ");
            double fahrenheit = sc.nextDouble();

            // aqui converte Fahrenheit para Celsius
            double celsius = (fahrenheit - 32.0) * 5.0 / 9.0;

            System.out.printf("Temperatura equivalente em Celsius: %.2f%n", celsius);

        } else if (escala == 'C') {

            System.out.print("Digite a temperatura em Celsius: ");
            double celsius = sc.nextDouble();

            // aqui converte Celsius para Fahrenheit
            double fahrenheit = celsius * 9.0 / 5.0 + 32.0;

            System.out.printf("Temperatura equivalente em Fahrenheit: %.2f%n", fahrenheit);
        }

        sc.close();
    }
}