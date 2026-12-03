package F01Ex01;

public class Pessoa {
//    Escreva um programa onde cria uma classe Pessoa
//    com atributos de nome, idade e altura.
//    Defina os métodos de acesso (getters) para todos os atributos.


    private String nome;
    private int idade;
    private double altura;
//REGRAS CRIACAO PESSOA - CONSTRUTOR

    Pessoa(String nome, int idade, double altura) {
        this.nome = nome;
        this.idade = idade;
        this.altura = altura;


    }


    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public double getAltura() {
        return this.altura;
    }

    public String setNome() {
        return this.nome;
    }
    public int setIdade() {
        return this.idade;
    }
    public double setAltura() {
        return this.altura;
    }



}

//    Na classe Main:
//    a) Crie duas instâncias da classe Pessoa,
//    defina os seus atributos usando o construtor.
//    b) Imprima o seu nome, idade e altura.



