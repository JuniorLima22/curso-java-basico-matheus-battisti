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
        System.out.println("Valor de hora: " + hora);

        if (hora < 12) {
            System.out.println("Bom dia!");
        } else if (hora < 18) {
            System.out.println("Boa tarde!");
        } else {
            System.out.println("Boa noite!");
        }
    }
}
