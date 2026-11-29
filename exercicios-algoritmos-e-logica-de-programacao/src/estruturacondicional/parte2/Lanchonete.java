package estruturacondicional.parte2;

// Enunciado problema Lanchonete

/*Problema "lanchonete"
Uma lanchonete possui cinco produtos, conforme a tabela abaixo:

Codigo  Especificacao       Preco
1       Cachorro quente     R$ 5.00
2       X-Salada             R$ 3.50
3       X-Bacon              R$ 4.80
4       Torrada simples     R$ 8.90
5       Refrigerante        R$ 7.32

Fazer um programa para ler o código de um produto e a quantidade
comprada. Em seguida, calcular e mostrar o valor total a pagar.
*/

// fim do enunciado lanchonete

import java.util.Scanner;

public class Lanchonete {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // recebe o codigo do produto comprado
        System.out.print("Codigo do produto comprado: ");
        int codigo = sc.nextInt();

        // recebe a quantidade de produtos comprados
        System.out.print("Quantidade comprada: ");
        int quantidade = sc.nextInt();

        // inicia o preco com zero
        double preco = 0.0;

        // verifica o codigo e define o preco correspondente
        switch (codigo) {
            case 1:
                preco = 5.00;
                break;
            case 2:
                preco = 3.50;
                break;
            case 3:
                preco = 4.80;
                break;
            case 4:
                preco = 8.90;
                break;
            case 5:
                preco = 7.32;
                break;
        }

        // multiplica o preco pela quantidade comprada
        double total = preco * quantidade;

        // mostra o valor final com duas casas decimais
        System.out.printf("Valor a pagar: R$ %.2f%n", total);

        sc.close();
    }
}