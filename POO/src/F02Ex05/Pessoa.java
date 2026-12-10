package F02Ex05;

public class Pessoa {
    private  String nome;
    private  int  idade;
    private  String cidade;
    private  String email;
    private String telemovel;

    //construtor. O que entra e o que nao


    public Pessoa(String nome, int idade, String cidade, String email, String telemovel) {
        this.nome = nome;
        this.idade = idade;
        this.cidade = cidade;
        this.email = email;
        this.telemovel = telemovel;
    }

    public String getNome() {
        return nome;
    }

    public int getIdade() {
        return idade;
    }

    public String getCidade() {
        return cidade;
    }

    public String getEmail() {
        return email;
    }

    public String getTelemovel() {
        return telemovel;
    }


    //to THIS or not to THIS
    public void exibirdetalhes(){
        System.out.println(this.nome + " | " + this.idade + " | " +this.email +  " | " + this.telemovel +  " | " + this.cidade);

    }
    
}
