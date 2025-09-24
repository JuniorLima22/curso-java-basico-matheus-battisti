package POO;

public class Pessoa {
    private String nome;
    private int idade = 0;
    private double altura = 0.0;
    private double peso = 0.0;

    public Pessoa(String nome, int idade, double altura, double peso) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;
        this.peso = peso;
    }

    public String getNome() {
        return nome;
    }

    public void setNome(String nome) {
        this.nome = nome;
    }

    public int getIdade() {
        return idade;
    }

    public void setIdade(int idade) {
        this.idade = idade;
    }

    public double getAltura() {
        return altura;
    }

    public void setAltura(double altura) {
        this.altura = altura;
    }

    public double getPeso() {
        return peso;
    }

    public void setPeso(double peso) {
        this.peso = peso;
    }  
    
    public double caucularIMC() {
        return this.peso / (this.altura * this.altura);
    }

    public String classificacaoIMC() {
        double imc = caucularIMC();
        if (imc < 18.5) {
            return "Abaixo do peso";
        } else if (imc >= 18.5 && imc < 25) {
            return "Peso normal";
        } else if (imc >= 25 && imc < 30) {
            return "Sobrepeso";
        } else {
            return "Obesidade";
        }
    }

    public String toString() {
        return "Nome: " + this.nome + ", Idade: " + this.idade + ", Altura: " + this.altura + ", Peso: " + this.peso;
    }
}
