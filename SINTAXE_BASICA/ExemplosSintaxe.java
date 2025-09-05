package SINTAXE_BASICA;

public class ExemplosSintaxe {
    public static void main(String[] args) {
        System.out.println("Imprimindo texto e concatenando valores: " + 34);

        System.out.println("\n" + "#### TIPOS PRIMITIVOS ####");
        int idade = 25;
        int anoAtual = 2025;

        System.out.println("Sua idade é: " + idade + " anos.");
        System.out.println("O ano é: " + anoAtual);

        double altura = 1.79;
        double pi = 3.14;
        System.out.println("Sua altura é: " + altura + "m.");
        System.out.println("O valor de PI é: " + pi);

        boolean verdadeiro = true;
        boolean falso = false;
        System.out.println("Verdadeiro: " + verdadeiro);
        System.out.println("Falso: " + falso);

        String nome = "Júnior Lima";
        String cidade = "Sobral";
        System.out.println("Seu nome é: " + nome);
        System.out.println("Você mora em: " + cidade);

        char sexo = 'M';
        char letra = 'J';
        System.out.println(nome + " começa com a letra: " + letra);
        System.out.println(nome + " é do sexo: " + sexo);

        System.out.println("\n" + "#### OPERADORES ARITMÉTICOS ####");

        int numeroA = 10;
        int numeroB = 3;
        double numeroC = 10;
        double numeroD = 3;
        System.out.println("Soma: " + (numeroA + numeroB));
        System.out.println("Subtração: " + (numeroA - numeroB));
        System.out.println("Multiplicação: " + (numeroA * numeroB));
        System.out.println("Divisão: " + (numeroA / numeroB));
        System.out.println("Divisão com resto: " + (numeroC / numeroD));
        System.out.println("Resto: " + (numeroC % numeroD));

        System.out.println("\n" + "#### OPERADORES INCREMENTO E DECREMENTO ####");

        int incremento = 10;
        System.out.println("Valor inicial: " + incremento);
        incremento++;
        System.out.println("Valor após incremento: " + incremento);

        int decremento = 5;
        System.out.println("Valor inicial: " + decremento);
        decremento--;
        System.out.println("Valor após decremento: " + decremento);

        System.out.println("\n" + "#### OPERADOERS COMPOSTO ####");
        System.out.println("OP COMPOSTO SOMA: " + (numeroA += 2));
        System.out.println("OP COMPOSTO SUBTRAÇÁO: " + (numeroB -= 15));
        System.out.println("OP COMPOSTO MULTIPLICAÇÃO: " + (numeroC *= 5));
    }
}
