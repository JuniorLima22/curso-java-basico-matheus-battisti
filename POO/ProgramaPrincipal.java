package POO;

public class ProgramaPrincipal {
    public static void main(String[] args) {
        System.out.println("#### CLASSE PESSOA ####");
        
        Pessoa pessoa1 = new Pessoa("Jr Lima", 35, 1.80, 90.0);

        System.out.println("Nome: " + pessoa1.getNome());
        System.out.println("Idade: " + pessoa1.getIdade());
        System.out.println("Altura: " + pessoa1.getAltura());
        System.out.println("Peso: " + pessoa1.getPeso());
        System.out.println("IMC: " + pessoa1.caucularIMC());
        System.out.println("Classificação IMC: " + pessoa1.classificacaoIMC());
        System.out.println("Apresentação de pessoa: " + pessoa1.toString());
    }
}
