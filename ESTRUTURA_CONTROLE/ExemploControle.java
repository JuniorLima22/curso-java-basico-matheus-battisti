package ESTRUTURA_CONTROLE;

import java.util.Random;

public class ExemploControle {
    public static void main(String[] args) {
        System.out.println("#### CONDICIONAIS IF, ELSE ####");

        Random gerador = new Random();
        int idade = gerador.nextInt(17, 20);
        System.out.println("Valor de idade: " + idade);

        if (idade >= 18) {
            System.out.println("Maior de idade.");
        } else {
            System.out.println("Menor de idade.");
        }

        System.out.println("\n #### CONDICIONAIS IF, ELSE E ELSE IF ####");
        int hora = gerador.nextInt(0, 24);
        System.out.println("Horario: " + hora + "h");

        if (hora < 12) {
            System.out.println("Bom dia!");
        } else if (hora < 18) {
            System.out.println("Boa tarde!");
        } else {
            System.out.println("Boa noite!");
        }

        System.out.println("\n #### OPERADORES DE COMPARAÇÃO ####");

        int numeroA = 10;
        int numeroB = 20;
        System.out.println("Número A: " + numeroA);
        System.out.println("Número B: " + numeroB);

        System.out.println("numeroA == numeroB: " + (numeroA == numeroB));
        System.out.println("numeroA != numeroB: " + (numeroA != numeroB));
        System.out.println("numeroA > numeroB: " + (numeroA > numeroB));
        System.out.println("numeroA >= numeroB: " + (numeroA >= numeroB));
        System.out.println("numeroA < numeroB: " + (numeroA < numeroB));
        System.out.println("numeroA <= numeroB: " + (numeroA <= numeroB));

        boolean condicao = gerador.nextBoolean();

        if (condicao) {
            System.out.println("condição é: " + condicao);
        } else {
            System.out.println("condição é: " + condicao);
        }

        System.out.println("\n #### OPERADORES LOGICOS ####");

        boolean temDinheiro = gerador.nextBoolean();
        boolean temTempo = gerador.nextBoolean();
        System.out.println("Valor de temDinheiro: " + temDinheiro);
        System.out.println("Valor de temTempo: " + temTempo);

        if (temDinheiro && temTempo) {
            System.out.println("Pode viajar!");
        } else {
            System.out.println("Não pode viajar!");
        }

        System.out.println("\n #### LAÇOS DE REPETIÇÃO - LOOPS ####");

        int contador = 0;

        System.out.println("-- LOOP WHILE --");
        while (contador <= 5) {
            System.out.println("Contador While: " + contador);
            contador++;
        }

        System.out.println("-- LOOP FOR --");
        for (int i = 0; i <= 7; i++) {
            System.out.println("Contador For: " + i);
        }

        System.out.println("\n #### LAÇOS DE REPETIÇÃO - EXERCÍCIOS ####");

        System.out.println("-- EXERCÍCIO 1 - SOMAR PARES E IMPARES --");
        int[] numeros = { 1, 2, 3, 4, 5, 6, 7, 8, 9 };
        int somarPar = 0;
        int somarImpar = 0;

        for (int num : numeros) {
            if (num % 2 == 0) {
                somarPar += num;
            } else {
                somarImpar += num;
            }

            // Identificar numero multiplo de 3
            if (num % 3 == 0) {
                System.out.println("O número " + num + " é multiplo de 3.");
            }
        }

        System.out.println("Soma dos pares: " + somarPar);
        System.out.println("Soma dos impares: " + somarImpar);
    }
}
