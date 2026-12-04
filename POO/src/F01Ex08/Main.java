package F01Ex08;

public class Main {
    public static void main(String[] args) {
        Produto produto01 = new Produto("camara", 28.5);
        produto01.exibirDetalhes();
        produto01.adquirirStock(24);
        produto01.exibirDetalhes();
        produto01.venderProduto(25);
        produto01.exibirDetalhes();


    }
}
