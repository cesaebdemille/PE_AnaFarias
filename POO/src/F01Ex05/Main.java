package F01Ex05;

public class Main {
    public static void main(String[] args) {
        //nome Classe?Objeto nome instancia = new Classe?Objeto()
        Carro mercedes = new Carro("Mercedes", "Classe A", "Azul", 2003);

        Carro lada = new Carro("lada", "trabanto", "Fluorescente", 1979);

        mercedes.ligar();
        lada.ligar();



    }
}
