package F01Ex07;

public class Aluno {

//Aluno com os seguintes atributos: 
//nome, idade, email, curso e média.
//O construtor deve receber os cinco atributos. 
//Crie métodos de acesso get para todos os atributos. 
//Crie métodos de acesso set para o curso e para a média.


    private String nome;
    private int idade;
    private String email;
    private String curso;
    private double media;

    public Aluno(String nome, int idade, String email, String curso, double media) {
        this.nome = nome;
        this.idade = idade;
        this.email = email;
        this.curso = curso;
        this.media = media;
    }
//object created as >nome = null, media = 0.0 ---> new object delivers values

    //serach order
    //local variable and parameters of calling methos
    //fields (CLASS)
    //INHERITED
//this redundante? IN SETTER IS REQUIRED
    //The parameter raio shadows (hides) the field raio. Without this., you'd write raio = raio;, which assigns the parameter to itself. The field never changes and you get no error, so the bug is silent.
    public String getNome() {
        return this.nome;
    }

    public int getIdade() {
        return this.idade;
    }

    public String getEmail() {
        return this.email;
    }

    public String getCurso() {
        return this.curso;
    }

    public double getMedia() {
        return this.media;
    }

    //    public String setNome(){ return  this.nome;}
//    public    int setIdade(){ return this.idade ;}
//    public String setEmail(){ return this.email ;}


    public void setCurso(String curso) {
        this.curso = curso;
    }
    // shadows the field.
    //SETS; DOESNT RETURN
    //SET THIS ON LEFT / STOL
    public void setMedia(double media) {
        this.media = media;
    }

    // Crie um método felizAniversario( ) que aumenta 1 à idade do Aluno.

    public void felizAniversario() {
        this.idade++;
        System.out.println();
    } //hum.....

    //Crie um método boolean situacaoAprovacao( )
//que com base na média retorna true se o aluno tiver aprovação
//ou false se o aluno estiver reprovado
//(se a média for maior que 9.5, considera-se aprovado).
    public boolean situacaoAprovacao() {
        return !(media < 9.5);
    }



}
