package F01Ex04;

public class Main {
    //Instâncie dois Círculos, definindo os seus atributos usando o construtor.
//Imprima na consola o perímetro e a área do maior círculo
    public static void main(String[] args) {

//nome Classe?Objeto nome instancia = new Classe?Objeto()

        Circulo circUm = new Circulo("azul", 8);
        Circulo circDois = new Circulo("verde", 3.5);

        double areaCircum = circUm.calcularArea();
        double areaCircdois = circDois.calcularArea();
        double periCircum = circUm.calcularPerimetro();
        double periCircdois = circDois.calcularPerimetro();

        //COMPARAR COM OS RAIOS
        if (circUm.getRaio() < circDois.getRaio()) {

            System.out.println("raio de 2 " + circDois.getRaio());

        } else {
            System.out.println("raio 1 " + circUm.getRaio());
        }

        //objectInstanceName.getVariavel()
        if (areaCircum < areaCircdois) {

            System.out.println("area de 2 " + +areaCircdois);
            System.out.println("peri de 2 " + periCircdois);

        } else {
            System.out.println("area 1 " + areaCircum);
            System.out.println("perimetro 1 " + periCircum);

        }


    }
}
