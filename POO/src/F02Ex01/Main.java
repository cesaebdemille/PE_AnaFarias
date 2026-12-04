package F02Ex01;

public class Main {
    public static void main(String[] args) {

        Carro papareformas = new Carro("piaggio", "tti", "Rosa", 1966, 24, 75, TipoCombustivel.DIESEL, 2);
        Carro carocha= new Carro("Volkswagen", "Carocha", "Azul", 1975, 50, 1300, TipoCombustivel.GASOLINA, 8.0);
        Carro golf= new Carro("Volkswagen", "Golf", "Preto", 2018, 150, 2000, TipoCombustivel.GPL, 5.5);
        Carro bmw = new Carro("BMW", "M3", "Branco", 2022, 480, 3000, TipoCombustivel.GPL, 10.2);

        papareformas.ExibirDetalhes();
        papareformas.ligar();
        carocha.ExibirDetalhes();
        carocha.ligar();
        golf.ExibirDetalhes();
        golf.ligar();
        bmw.ExibirDetalhes();
        bmw.ligar();





    }

}
