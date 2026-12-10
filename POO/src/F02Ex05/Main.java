package F02Ex05;

public class Main {
    public static void main(String[] args) {

        //para ter uma agenda tenho que inicializar individuos, e dpois a agenda
        Pessoa individuo01 = new Pessoa("Marta", 28, "Porto", "marta.silva@mail.com", "912345678");
        Pessoa individuo02 = new Pessoa("Xavier", 64, "Lisboa", "ba@dfgh.com", "945844316");
        Pessoa individuo03 = new Pessoa("Rui", 35, "Braga", "rui.costa@mail.com", "963214587");
        Pessoa individuo04 = new Pessoa("Inês", 22, "Coimbra", "ines.p@mail.com", "927654321");
        Pessoa individuo05 = new Pessoa("Tiago", 47, "Faro", "tiago.m@mail.com", "936789012");
        Pessoa individuo06 = new Pessoa("Sofia", 19, "Aveiro", "sofia.r@mail.com", "918273645");
        Pessoa individuo07 = new Pessoa("Joaquim", 71, "Évora", "joaquim.a@mail.com", "965432198");
        Pessoa individuo08 = new Pessoa("Ana", 46, "Figueira", "aa@bn.com", "93123456");
        Pessoa individuo09 = new Pessoa("jorge", 64, "Lisboa", "ba@dfgh.com", "945844316");

//        individuo01.exibirdetalhes();
//        individuo02.exibirdetalhes();
//        individuo03.exibirdetalhes();
//        individuo04.exibirdetalhes();

        //esta agenda tem nome?
        //loopar isto???
        Agenda amigos = new Agenda(2026, 2000);
        //loopar isto???
        amigos.adicionarPessoa(individuo01);
        amigos.adicionarPessoa(individuo02);
        amigos.adicionarPessoa(individuo03);
        amigos.adicionarPessoa(individuo04);
        amigos.adicionarPessoa(individuo05);
        amigos.adicionarPessoa(individuo06);
        amigos.adicionarPessoa(individuo09);

//        amigos.imprimirlistaContactos();
        amigos.pesquisarContactos("lisboa");
//


    }
}
