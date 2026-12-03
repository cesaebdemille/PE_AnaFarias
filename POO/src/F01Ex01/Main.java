package F01Ex01;

public class Main {

    public static void main(String[] args) {

        //instanciar
        Pessoa pessoa1 = new Pessoa("Ana",46,1.66);

        Pessoa pessoa2 = new Pessoa("Xavier",64,1.33);

        System.out.println(pessoa1.getNome());
        System.out.println(pessoa1.getIdade());
        System.out.println(pessoa1.getAltura());

    }

}
