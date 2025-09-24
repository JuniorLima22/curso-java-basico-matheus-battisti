package PROJETO;

import java.util.Scanner;

public class Calculadora {
    public static void main(String[] args) {
        System.out.println("#### CALCULADORA JAVA ####");

        Scanner scanner = new Scanner(System.in);

        int opcao = 0;

        do {
            System.out.println("\n-- SELECIONE UMA OPERAÇÂO --");
            System.out.println("1. Adição");
            System.out.println("2. Subtração");
            System.out.println("3. Multiplicação");
            System.out.println("4. Divisão");
            System.out.println("0. Sair");

            opcao = scanner.nextInt();

            if (opcao >= 1 && opcao <= 4) {
                System.out.println("Digite o primeiro número: ");
                double num1 = scanner.nextDouble();

                System.out.println("Digite o segundo número: ");
                double num2 = scanner.nextDouble();

                double resultado = 0;
                boolean operacaoValida = true;

                switch (opcao) {
                    case 1:
                        resultado = adicao(num1, num2);
                        break;

                    case 2:
                        resultado = subtracao(num1, num2);
                        break;

                    case 3:
                        resultado = multipicacao(num1, num2);
                        break;

                    case 4:
                        if (num2 != 0) {
                            resultado = divisao(num1, num2);
                        } else {
                            System.out.println("\n-- DIVISÃO POR 0! --");            
                            operacaoValida = false;
                        }
                        break;

                    default:
                        operacaoValida = false;
                        break;
                }

                if (operacaoValida) {
                    System.out.println("Resultado: " + resultado);
                } else {
                    System.out.println("\n-- OPERAÇÃO INVÁLIDA --");    
                }

            } else if (opcao != 0) {
                System.out.println("\n-- OPÇÃO INVÁLIDA --");
            }

        } while (opcao != 0);

        System.out.println("#### CALCULADORA JAVA ENCERRADA ####");
        scanner.close();
    }

    public static double adicao(double num1, double num2) {
        return num1 + num2;
    }

    public static double subtracao(double num1, double num2) {
        return num1 - num2;
    }

    public static double multipicacao(double num1, double num2) {
        return num1 * num2;
    }

    public static double divisao(double num1, double num2) {
        return num1 / num2;
    }
}
