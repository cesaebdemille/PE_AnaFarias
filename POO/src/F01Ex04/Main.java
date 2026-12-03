package F01Ex04;

public class Main {
    //Instâncie dois Círculos, definindo os seus atributos usando o construtor.
//Imprima na consola o perímetro e a área do maior círculo
    public static void main(String[] args) {

//nome Classe?Objeto nome instancia = new Classe?Objeto()

        Circulo circUm = new Circulo("azul", 3.5);
        Circulo circDois = new Circulo("verde", 8);

        double areaCircum = circUm.calcularArea();
        double areaCircdois = circDois.calcularArea();
        double periCircum = circUm.calcularPerimetro();
        double periCircdois = circDois.calcularPerimetro();


        //objectInstanceName.getVariavel()
        if(areaCircdois > areaCircum){

            System.out.println("area de 2 "+  + areaCircdois);
            System.out.println("area 2 " + periCircdois);

        }else{
            System.out.println("area 1 "+areaCircdois);
            System.out.println("perimetro 1 " + periCircdois);

        }


    }
}
