package rebirth;

import java.io.File;
import java.util.Scanner;

//SuporteTrabalhoPratico menu inicial
public static void mainMenu(){
    Scanner input = new Scanner(System.in);
    int choice;

    do {
        System.out.println("=========== GRANDEECRA ===========");
        System.out.println("Grandes histórias merecem um grande ecrã.");
        System.out.println("1 - ADMIN");
        System.out.println("2 - CLIENTE");
        System.out.println("0 - SAIR");
        System.out.println("==================================");
        System.out.print("\nSua escolha: ");
        choice = input.nextInt();

        switch (choice) {

            case (1):
                System.out.println("menu admin");
                break;

            case (2):
                System.out.println("menu cliente");
                break;
            case (0):
                System.out.println("terminado");
                break;

            default:
                System.out.println("Escolha inválida");

        }
    } while (choice != 0);

}





public class menuInicio {
    public static void main(String[] args) {


        public static void adminMenu(){
            Scanner input = new Scanner(System.in);
            String username;
            String password;
            Scanner sc = new Scanner()
            File credenciais = new File("AssetsGC/GrandeEcra_AdminLogin.csv");

                System.out.println("==================================");
                System.out.print("\nSeu username: ");
                username = input.next();
                    if





        }



    }

}
