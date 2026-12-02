package FINAL;

import java.util.Scanner;

import static FINAL.FilePaths.FILMES;
import static FINAL.Multitools.readNumber;


public class Main {
    public static void main(String[] args) {

// ^(.*)$  System.out.println("$1");


        //perguntar mostrar -- responder input --- repetir
        //inteiros 1, 2 e 0
        //quem le !0 -- while

        Scanner input = new Scanner(System.in);
        int opcao;


        do {
            System.out.println("=========== GRANDEECRA ===========");
            System.out.println("Grandes histórias merecem um grande ecrã.");
            System.out.println("");
            System.out.println("1 - ADMIN");
            System.out.println("2 - CLIENTE");
            System.out.println("0 - SAIR");
            System.out.println("==================================");
            System.out.print("\nOpção: ");
            opcao = readNumber(input,"Nao e um numero. Tente de novo: ");

            switch (opcao) {
                case (1):
                    if (Admin.validAdmin(input) == true){
                        Admin.menuAdmin(input);
                    }else {
                        System.out.println("**********************************");
                        System.out.println("*******Credenciais invalidas******");
                        System.out.println("**********************************");
                    }
                    break;
                case (2):
                    Cliente.menuCliente(input);
                    break;
                case (0):
                    break;
                default:
                    System.out.println("\n\nopcao invalida\n\n");
            }
        } while (opcao != 0);




    }
}
