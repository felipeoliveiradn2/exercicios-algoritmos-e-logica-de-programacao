package estruturasrepetitivas.parte1;

// Enunciado problema combustivel

/*
Problema "combustivel" (adaptado de URI 1134)

1 - Alcool
2 - Gasolina
3 - Diesel
4 - Fim

Ler os codigos informados pelos clientes.
Se o codigo for invalido, pedir novamente.

Quando o codigo for 4, encerrar e mostrar
a quantidade de cada combustivel.
*/

// fim do enunciado combustivel

import java.util.Scanner;

public class Combustivel {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para contar cada tipo de combustivel
        int alcool = 0, gasolina = 0, diesel = 0, codigo;

        // pedimos o primeiro codigo
        System.out.print("Informe um codigo (1, 2, 3) ou 4 para parar: ");
        codigo = sc.nextInt();

        // enquanto o codigo nao for 4, continuamos recebendo valores
        while (codigo != 4) {

            // verificamos qual combustivel foi escolhido
            if (codigo == 1) {
                alcool++;
            }
            else if (codigo == 2) {
                gasolina++;
            }
            else if (codigo == 3) {
                diesel++;
            }

            // pedimos outro codigo
            System.out.print("Informe um codigo (1, 2, 3) ou 4 para parar: ");
            codigo = sc.nextInt();
        }

        // mostramos o encerramento e a quantidade de cada combustivel
        System.out.println("MUITO OBRIGADO");
        System.out.println("Alcool: " + alcool);
        System.out.println("Gasolina: " + gasolina);
        System.out.println("Diesel: " + diesel);

        sc.close();
    }
}
