package F01Ex08;

public class Produto {
//atributos: nome, preço e quantidade em stock.

    private String nome;
    private double preco;
    private int stock = 0;

    public Produto(String nome, double preco) {
        this.nome = nome;
        this.preco = preco;
    }
//O construtor deve receber o nome e o preço.
//A quantidade em stock deve começar, por predefinição, a 0.
//Crie métodos de acesso get para todos os atributos.


    public String getNome() {
        return this.nome;
    }

    public double getPreco() {
        return this.preco;
    }

    public int getStock() {
        return this.stock;
    }

 public void exibirDetalhes(){
     System.out.println(getNome()+ " " +getStock()+ " " +getPreco());
 }

//Crie método de acesso set para o preço.

    public void setPreco(double preco) {
        preco = this.preco;
    }

    //Crie um método para adquirirStock,
//que recebe um inteiro como parâmetro e incrementa ao stock existente,
//deve apresentar mensagem de confirmação.
    public void adquirirStock(int income) {
        this.stock += income;
        System.out.println("novo stock = " + this.stock);
    }

//Crie um método para venderProduto,
//que recebe um inteiro como parâmetro que é a quantidade a ser vendida,
//analise se temos stock suficiente para satisfazer o pedido.
//Se tivermos stock, efetuamos a venda, apresentamos
//uma mensagem de sucesso incluindo o total da compra, e decrementamos ao stock.
//Se não tivermos stock,
//apresentamos mensagem de indisponibilidade de stock, e não alteramos o stock, uma vez que a venda não é
//efetuada
    public void venderProduto(int quantidade){
        if(this.stock>= quantidade){
            this.stock -= quantidade;
            System.out.println("Venda de " +quantidade + " " + getNome());
        }else System.out.println("Venda nao realizada");
    }

//
}
