package F02Ex01;

public class Carro {
    public class Carro {
//    Crie uma classe chamada Carro com os seguintes atributos:
//    marca, modelo, cor e ano de fabrico.
//    Crie um método na classe
//    Carro chamado ligar que imprime a mensagem "O {marca} {modelo} {cor} está
//    ligado…". Por exemplo: “O Mercedes A250e branco está ligado…”.

        private String marca;
        private String modelo;
        private String cor;
        private int ano;
        private int cilindrada;
        private Combustivel


        public enum Combustivel{
            DIESEL, GASOLINA,GPL
        }
    }
        //
        public Carro(String marca, String modelo, String cor, int ano) {
            this.marca = marca;
            this.modelo = modelo;
            this.cor = cor;
            this.ano = ano;
        }

        public String getMarca() {
            return marca;
        }

        public void setMarca(String marca) {
            this.marca = marca;
        }

        public String getModelo() {
            return modelo;
        }

        public void setModelo(String modelo) {
            this.modelo = modelo;
        }

        public String getCor() {
            return cor;
        }

        public void setCor(String cor) {
            this.cor = cor;
        }

        public int getAno() {
            return ano;
        }

        public void setAno(int ano) {
            this.ano = ano;
        }

//METODO

        public void ligar() {
            System.out.printf("O " + marca + " " + modelo + " " + "esta ligado…");
        }


}
