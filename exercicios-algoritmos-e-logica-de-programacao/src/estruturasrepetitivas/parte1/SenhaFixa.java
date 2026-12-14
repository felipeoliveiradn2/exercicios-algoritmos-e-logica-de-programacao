
package estruturasrepetitivas.parte1;

// Enunciado problema senha_fixa

/*
Problema "senha_fixa" (adaptado de URI 1114)

Escreva um programa que repita a leitura de uma senha até que ela seja válida.

Para cada senha incorreta, mostrar a mensagem:
"Senha Invalida! Tente novamente:"

Quando a senha estiver correta, mostrar:
"Acesso Permitido"

A senha correta é 2002.
*/

// fim do enunciado senha_fixa

import java.util.Scanner;

public class SenhaFixa {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // criamos a variavel para guardar a senha digitada
        int senha;

        // pedimos para digitar a senha
        System.out.print("Digite a senha: ");
        senha = sc.nextInt();

        // enquanto a senha estiver incorreta, pedimos novamente
        while (senha != 2002) {

            System.out.print("Senha Invalida! Tente novamente: ");
            senha = sc.nextInt();
        }

        // quando a senha estiver correta, liberamos o acesso
        System.out.println("Acesso permitido!");

        sc.close();
    }
}
