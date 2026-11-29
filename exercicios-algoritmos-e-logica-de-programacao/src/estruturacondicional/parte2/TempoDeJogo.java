package estruturacondicional.parte2;

// Enunciado problema Tempo_de_jogo

/*Problema "tempo_de_jogo"
Fazer um programa para ler a hora inicial e a hora final de um jogo.
Em seguida, calcular e mostrar a duração do jogo em horas.

O jogo pode começar em um dia e terminar no dia seguinte,
considerando que sua duração mínima é de uma hora e máxima de 24 horas.
*/

// fim do enunciado tempo_de_jogo

import java.util.Scanner;

public class TempoDeJogo {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        // recebe a hora inicial e a hora final do jogo
        System.out.print("Hora inicial: ");
        int horaInicial = sc.nextInt();

        System.out.print("Hora final: ");
        int horaFinal = sc.nextInt();

        int duracao;

        // verifica se o jogo terminou no mesmo dia
        if (horaFinal > horaInicial) {
            duracao = horaFinal - horaInicial;
        } else {
            // calcula o tempo restante ate meia-noite e soma a hora final
            duracao = (24 - horaInicial) + horaFinal;
        }

        // mostra a duracao total do jogo
        System.out.println("O JOGO DUROU " + duracao + " HORA(S)");

        sc.close();
    }
}