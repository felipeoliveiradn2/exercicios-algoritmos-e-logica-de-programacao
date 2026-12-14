package estruturasrepetitivas.parte2;

// Enunciado problema experiencias

/*
Problema "experiencias" (adaptado de URI 1094)

Ler a quantidade de casos de teste.

Cada caso possui a quantidade de cobaias utilizadas
e o tipo de cobaia: C (coelho), R (rato) ou S (sapo).

No final, mostrar o total de cobaias, a quantidade
de cada tipo e o percentual de cada uma em relacao ao total.
*/

// fim do enunciado experiencias

import java.util.Scanner;

public class Experiencia {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos as variaveis para guardar os totais de cada cobaia
        int n, quantidade, total = 0;
        int coelhos = 0, ratos = 0, sapos = 0;
        char tipo;

        // perguntamos quantos casos de teste serao realizados
        System.out.print("Quantos casos de teste serao digitados? ");
        n = sc.nextInt();

        // repetimos a leitura de acordo com a quantidade de casos
        for (int i = 0; i < n; i++) {

            // pedimos a quantidade de cobaias utilizadas
            System.out.print("Quantidade de cobaias: ");
            quantidade = sc.nextInt();

            // pedimos o tipo de cobaia
            System.out.print("Tipo de cobaia: ");
            tipo = sc.next().charAt(0);

            // somamos a quantidade ao total geral
            total = total + quantidade;

            // verificamos qual tipo de cobaia foi informado
            if (tipo == 'C') {
                coelhos = coelhos + quantidade;
            }
            else if (tipo == 'R') {
                ratos = ratos + quantidade;
            }
            else if (tipo == 'S') {
                sapos = sapos + quantidade;
            }
        }

        // calculamos o percentual de cada tipo de cobaia
        double percentualCoelhos = (double) coelhos / total * 100;
        double percentualRatos = (double) ratos / total * 100;
        double percentualSapos = (double) sapos / total * 100;

        // mostramos o relatorio final
        System.out.println("RELATORIO FINAL:");
        System.out.println("Total: " + total + " cobaias");
        System.out.println("Total de coelhos: " + coelhos);
        System.out.println("Total de ratos: " + ratos);
        System.out.println("Total de sapos: " + sapos);

        // mostramos os percentuais com duas casas decimais
        System.out.printf("Percentual de coelhos: %.2f%n", percentualCoelhos);
        System.out.printf("Percentual de ratos: %.2f%n", percentualRatos);
        System.out.printf("Percentual de sapos: %.2f%n", percentualSapos);

        sc.close();
    }
}
