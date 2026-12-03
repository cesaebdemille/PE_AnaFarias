package F01Ex02;

public class main {

    //field
//Na classe Main:
//a) Crie uma instância da classe Edifício,
//definindo os seus atributos usando o construtor.
//b) Imprima na consola as específicações do edifício.
//c) Troque a cor do edifício (usando o set apropriado).
//d) Imprima na consola as específicações do edifício.
//e) Tente trocar outro atributo (como por exemplo: rua ou cidade). Irá perceber que não é permitido,
//pois na altura da criação da classe, ao não definirmos um método de acesso set para esses
//atributos, bloqueamos a sua alteração.

    /// /endfield
    public static void main(String[] args) {

        Edificio andrade = new Edificio("Andrade", "Rua Abril", "azul", "amarelo",3, false);

        //getter METODO () retorna NADA
        System.out.println(andrade.getNome());

        andrade.setCorFachada("verde");
        System.out.println(andrade.getCorFachada());

    }
}
