package F02Ex05;

public class Agenda {
    private int anoCriacao = 2025;
    private Pessoa[] listaContactos;
    //leitura lieral como accao?
    //criar um array de certo tipo com certos atributos
    // A partir de uma classe CLARIFICAR

    //O construtor recebe o tamanho da lista de contactos
    // e inicializa a lista de contactos (vazia)


    //inicializar Vazio> ao passar a var nao inicializada do length como argumento,
    // ele ]e null?
    public Agenda(int anoCriacao, int maxContactos) {
        this.anoCriacao = anoCriacao;
        this.listaContactos = new Pessoa[maxContactos];
        //inicializar array vazio?
        //LINHA AUTOMATICA> this.listaContactos = listaContactos
    }

    //passar objecto como parametro duvida VAR QUE PERTENCE A UM ARRAY? OU CLASSE
    public void adicionarPessoa(Pessoa novaPessoa){
        for(int i=0; i< this.listaContactos.length; i++){
            //se este lugar da posicao igual ao i  do for estiver null ,
            if (this.listaContactos[i] == null) {
                //atribui o incoming object a posicao i
                this.listaContactos[i]= novaPessoa;
                System.out.println("Adicionado " +  "" + novaPessoa.getNome() ); //posicao na agenda?
                //getNome ]e metodo
                return; // para O IF? ou tudo> parara de preencher as posicoes seguintes
            }
        }
    }

    // POR AGORA A44
    public void imprimirlistaContactos(){
        for(int i=0; i < listaContactos.length; i++ ){
            //to THIS OR NOT TO this
            if(this.listaContactos[i] != null){
                //nesta posicao do array esta a PESSOA. exibirDetalhes
                // da posicao do array
                this.listaContactos[i].exibirdetalhes();
                //look at type look at return
            }
        }
    }

    public void pesquisarContactos(String cidade){
        for(int i=0; i < listaContactos.length; i++ ){
            if(this.listaContactos[i] != null &&   this.listaContactos[i].getCidade().equalsIgnoreCase(cidade)){

                //pos[i]-* OBJECTO
                System.out.println( "just a flag"+ this.listaContactos[i].getNome());

            }
        }

    }

}
