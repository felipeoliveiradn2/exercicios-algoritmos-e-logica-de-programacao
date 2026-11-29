package estruturacondicional.parte2;

// Enunciado problema Multiplos

/*Problema "multiplos"
Fazer um programa para ler dois números inteiros.
Em seguida, verificar se eles são múltiplos entre si.

Mostrar "Sao multiplos" caso sejam múltiplos ou
"Nao sao multiplos" caso contrário.
*/

// fim do enunciado multiplos

import java.util.Scanner;

    public class Multiplos {

        public static void main(String[] args) {

            Scanner sc = new Scanner(System.in);

            // recebe os dois numeros inteiros
            System.out.println("Digite dois numeros inteiros:");

            int numero1 = sc.nextInt();
            int numero2 = sc.nextInt();

            // verifica se um numero e divisivel pelo outro, resto 0, pode ser dividido
            if (numero1 % numero2 == 0 || numero2 % numero1 == 0) {

                System.out.println("Sao multiplos");

            } else {

                System.out.println("Nao sao multiplos");

            }

            sc.close();

        }
}