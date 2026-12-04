package F02Ex01;

import static F02Ex01.TipoCombustivel.DIESEL;

public class Carro {



    private String marca;
    private String modelo;
    private String cor;
    private int ano;
    private int potencia;
    private int cilindrada;
    private TipoCombustivel combustivel;
    private double consumoLitros;




    //


    public Carro(String marca, String modelo, String cor, int ano, int potencia, int cilindrada, TipoCombustivel combustivel, double consumoLitros) {
        this.marca = marca;
        this.modelo = modelo;
        this.cor = cor;
        this.ano = ano;
        this.potencia = potencia;
        this.cilindrada = cilindrada;
        this.combustivel = combustivel;
        this.consumoLitros = consumoLitros;

    }

    public String getMarca() {
        return marca;
    }

    public String getModelo() {
        return modelo;
    }

    public String getCor() {
        return cor;
    }

    public int getAno() {
        return ano;
    }

    public int getPotencia() {
        return potencia;
    }

    public int getCilindrada() {
        return cilindrada;
    }



    public double getConsumoLitros() {
        return consumoLitros;
    }

    public TipoCombustivel getCombustivel() {
        return combustivel;
    }

    //DETALHES
    public void ExibirDetalhes() {
        System.out.println(this.marca+" | "+this.modelo+" | "+this.cor+" | "+this.ano+" | "+this.cilindrada+" | "+this.consumoLitros+" | "+this.potencia+" | "+this.combustivel);
    }

    //METODO
    public int idade() {
        return 2026 - this.ano;
    }

    public void ligar() {
        if (idade() > 30) {

            //Syntax : this constructor-s X  xxx equals the enum-s value
            if (this.combustivel.equals(TipoCombustivel.DIESEL)) {
                System.out.println("Custa a pegar...o carro esta ligado");
                System.out.println("Vruum-vrum");
            } else {
                System.out.println(", Deita um pouco de fumo. Custa a pegar...o carro esta ligado");
                System.out.println("Vruum-vrum");

            }
        } else if (potencia < 250) {
            System.out.println("O carro esta ligado");
            System.out.println("Vruummmmmmmmmmmmmm");
        } else {
            System.out.println("O carro esta ligado");
            System.out.println("VRRRRAAAAAOOOOOOOOMMMMM!");
        }
    }

//Crie um método corrida que recebe um adversário por parâmetro e retorna o Carro vencedor.
// O vencedor é o carro com mais potência
// (caso seja a mesma o fator de desempate é a cilindrada (o maior ganha),
//caso contrário o fator de desempate é a idade (o mais recente ganha),
// caso contrário temos empate e retorna null.

    //metodo publico da classe Carro chamado corrida que recebe um objecto como parametro/argumenbto? a que vamos chamar adversario
//public Carro corrida(Carro adversario){
//    //se a especificacao potencia deste objecto
//    if(this.potencia = adversario.potencia &&  ){
//        System.out.println("Vencedor");
//    }
//
//    }

}


}



