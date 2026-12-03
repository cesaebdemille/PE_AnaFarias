package F01Ex04;

public class Circulo {

//    cria uma classe Círculo com atributos de cor e raio.
//    dois métodos para calcular a área e o perímetro do Circulo
//    (não aceitam parâmetros e tem retorno do resultado).

private double raio;
private String cor;


//OBJETO nome(TYPE var, TYPE var...
    public Circulo(String cor, double raio) {
        this.cor = cor;
        this.raio = raio;
    }

    public double getRaio() {
        return raio;
    }

    public String getCor() {
        return cor;
    }

    public void setRaio(double raio) {
        this.raio = raio;
    }

    public void setCor(String cor) {
        this.cor = cor;
    }

    public double calcularArea(){
        double area = 2* raio *raio * (3.14);
        return area;
    }
    public double calcularPerimetro(){
        double perimetro =  raio *raio * (3.14);
        return perimetro;
    }

}
