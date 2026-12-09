package F01Ex10;

public class Main {
    public static void main(String[] args) {

        ContaBancaria conta01 = new ContaBancaria("12345678910", "joao");
        ContaBancaria conta02 = new ContaBancaria("12356678912", "marta");

        //QUALIFIER.METHOD(PAR)
        conta02.exibirDetalhes();
        conta02.levantar(100);
        conta02.depositar(200);
        conta02.pedirEmprestimo(50);
        conta02.exibirDetalhes();
        conta02.levantar(100);
        conta02.exibirDetalhes();
        conta01.transferir(conta02, 55);
        conta01.exibirDetalhes();
        conta02.exibirDetalhes();
        conta01.transferir(conta02, 55);

        conta01.exibirDetalhes();
        conta02.exibirDetalhes();



    }

}
