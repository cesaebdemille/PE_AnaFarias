package F01Ex02;

public class Edificio {

    //field
//cria uma classe Edifício com atributos de 
//nome, rua, cidade, cor da fachada,
//número de andares e garagem (boolean: true se tem garagem ou false se não tem garagem).
//Defina os métodos de acesso (getters) para todos os atributos. 
//Defina os métodos de acesso (setters) para a cor
//da fachada.
//
//    metodo: NomeClasse(argumentos)
    /// /endfield

        private String nome;
        private String rua;
        private String cidade;
        private String corFachada;
        private int andares;
        private boolean temGaragem;

    public Edificio(String nome, String rua, String cidade, String corFachada, int andares, boolean temGaragem) {
        this.nome = nome;
        this.rua = rua;
        this.cidade = cidade;
        this.corFachada = corFachada;
        this.andares = andares;
        this.temGaragem = temGaragem;
    }

    public String getNome () {
            return nome;
        }



        public String getRua () {
            return rua;
        }



        public String getCidade () {
            return cidade;
        }



        public String getCorFachada () {
            return corFachada;
        }

        public void setCorFachada (String corFachada){
            this.corFachada = corFachada;
        }

        public int getAndares () {
            return andares;
        }



        public boolean isTemGaragem () {
            return temGaragem;
        }


    }



