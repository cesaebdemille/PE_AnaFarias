package F01Ex10;

public class ContaBancaria {
    //REGION ENUNCIADO 10
/*classeContaBancaria  atributos:
iban, titular e saldo.
*O construtor deve receber o iban e o titular.
O saldo deve ser definido, por predefinição, a 0.
*Crie o método depositar( )
que recebe um valor real por parâmetro e incrementa esse valor ao saldo. Apresente
*uma mensagem de confirmação, como por exemplo: “1000€ depositados na conta 12345”.

*Crie o método levantar( ) que recebe um valor real por parâmetro e decrementa esse valor ao saldo. Tenha em
*atenção que, para levantar uma determinada quantia, a conta deve ter saldo suficiente. Caso a conta tenha
*saldo suficiente, apresenta mensagem de confirmação, como por exemplo: “500€ levantados da conta 12345”.
*Caso não tenha saldo suficiente, deve apresentar mensagem de erro: “Saldo insuficiente na conta 12345.
*Levantamento de 4000€ foi recusado”.

*Crie o método transferencia, que recebe a Conta de Destino e o valor a transferir por parâmetro. Tenha em
*atenção que, para transferir uma determinada quantia, a conta deve ter saldo suficiente. Caso a conta tenha
*saldo suficiente, apresenta mensagem de confirmação, como por exemplo: “5 */
    //ENDREGION

    String iban;
    String titular;
    double saldo = 0;
    int anoAbertura = 2025;
    double margemEmprestimo = 0.5;
    double divida = 0;


    //Sendo assim, o construtor não muda a nível de parâmetros??
    //tem a ver com o new
    public ContaBancaria(String iban, String titular) {
        this.iban = iban;
        this.titular = titular;
    }

    public String getIban() {
        return iban;
    }

    public String getTitular() {
        return titular;
    }

    public double getSaldo() {
        return saldo;
    }

    public void exibirDetalhes() {
        System.out.println(this.titular + " | " + this.iban + " | " + this.saldo);
    }


    //
    public void depositar(double deposito) {
        this.saldo += deposito;
        System.out.println(deposito + " EUR depositados na conta " + iban);

    }

    //void = não entrega nada de volta a quem o chamou.
    public void levantar(double levantamento) {
        if (this.saldo <= 0) {
            System.out.println("Saldo insuficiente na conta " + iban + " , levantamento de " + levantamento + " EUR recusado");
        } else {
            this.saldo -= levantamento;
            System.out.println(levantamento + " EUR levantados conta " + iban + " ");
        }
    }

    //(Objecto nome,
    public void transferir(ContaBancaria contaDestino, double valor){
        //usar boolean
        if (contaDestino.saldo <=0 || (contaDestino.saldo - valor) <=0 ){
            System.out.println("Saldo insuficiente na conta " + contaDestino.iban + " , transferencia de " + valor + " EUR recusada");
        } else {
            this.saldo += valor;
            contaDestino.saldo -= valor;
            System.out.println(valor + " EUR transferidos da conta " + contaDestino.iban + " para " + this.iban);

        }
    }

 public void pedirEmprestimo(double emprestimo){
     if (this.saldo*this.margemEmprestimo < emprestimo || divida > 0){
         System.out.println("nao");
     }

 }


}