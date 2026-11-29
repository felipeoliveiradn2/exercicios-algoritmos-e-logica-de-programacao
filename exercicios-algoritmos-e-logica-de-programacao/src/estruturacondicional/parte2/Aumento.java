package estruturacondicional.parte2;

// Enunciado problema Aumento

/*Problema "aumento"
Fazer um programa para ler o salário de uma pessoa.
Em seguida, calcular o aumento salarial conforme as seguintes faixas:

Salários até R$ 1000.00: aumento de 20%
Salários acima de R$ 1000.00 até R$ 3000.00: aumento de 15%
Salários acima de R$ 3000.00 até R$ 8000.00: aumento de 10%
Salários acima de R$ 8000.00: aumento de 5%

Mostrar o novo salário, o valor do aumento e a porcentagem aplicada.
*/

// fim do enunciado aumento

import java.util.Scanner;

    public class Aumento {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // recebe o salario atual da pessoa
            System.out.print("Digite o salario da pessoa: ");
            double salario = sc.nextDouble();

            // verifica a faixa salarial e define a porcentagem de aumento
            double porcentagem;

            if (salario <= 1000.00) {
                porcentagem = 20;
            } else if (salario <= 3000.00) {
                porcentagem = 15;
            } else if (salario <= 8000.00) {
                porcentagem = 10;
            } else {
                porcentagem = 5;
            }

            // calcula o valor do aumento
            double aumento = salario * porcentagem / 100.0;

            // soma o aumento ao salario atual
            double novoSalario = salario + aumento;

            // mostra os resultados com duas casas decimais
            System.out.printf("Novo salario = R$ %.2f%n", novoSalario);
            System.out.printf("Aumento = R$ %.2f%n", aumento);
            System.out.printf("Porcentagem = %.0f %%%n", porcentagem);

            sc.close();
        }
    }