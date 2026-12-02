package FINAL;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.Scanner;

import static FINAL.Admin.AUXresetLotacaoSala;
import static FINAL.FilePaths.*;
import static FINAL.Multitools.*;


public class Cliente {

// 2 CLIENTE:
//entra direto no menu CLIENTE
// 0 em cada submenu: volta ao menu inicial
// só o 0 do menu inicial termina o programa

//estrutura de decisao (etiquetas) nested em estrutura de repeticao (condicoes)
//recebe: scanner input what is does and what funcrion does with it
//devolve: nada void

    /**
     * Shows Client Menu Area Options and executes chosen option
     *
     * @param input main's keyboard Scanner (shared; not closed here)
     */
    public static void menuCliente(Scanner input) {

        int opcao;

        do {
            System.out.println("1 - Novo registo");
            System.out.println("2 - Consultar cartaz cinematografico");
            System.out.println("3 - Pesquisar filmes");
            System.out.println("4 - Visualizar mapa de uma sala");
            System.out.println("5 - Reservar bilhetes");
            System.out.println("6 - Recomendar filmes");
            System.out.println("7 - Quiz cinematografico");
            System.out.println("0 - Voltar");
            System.out.print("\nOpção: ");
            opcao = readNumber(input, "Nao e um numero. Tente de novo: ");

            switch (opcao) {
                case (1):
                    registoCiente(input);
                    break;
                case (2):
                    printFile(CARTAZ, "indisponivel");
                    break;
                case (3):
                    pesquisarFilme(FILMES, input);
                    break;
                case (4):
                    verSalaMapa(input);
                    break;
                case (5):
                    System.out.println("5");
                    break;
                case (6):
                    System.out.println("6");
                    break;
                case (7):
                    System.out.println("6");
                    break;
                case (0):
                    break;
                default:
                    System.out.println("opcao invalida");
            }

        } while (opcao != 0);


    }

    //region CLIENTE1
    //endregion

    /**
     *
     * @param input
     */
    public static void registoCiente(Scanner input) {
        System.out.println("========== CLIENTE NOVO ==========");
        System.out.print("NOME: ");
        String name = input.nextLine();
        // todo validarcomo deve ser
        System.out.print("TELEFONE: ");
        int phone = readNumber(input, "INSIRA SEM ESPACOS: ");
        System.out.print("EMAIL: ");
        String email = input.nextLine();
        System.out.println("==================================");
        System.out.println("Cliente inserido com sucesso");
        System.out.println("==================================");
        System.out.println("nome:" + name);
        System.out.println("telefone:" + phone);
        System.out.println("email: " + email);
        System.out.println("==================================");
    }

    //region CLIENTE3
    //Solicitar um género cinematográfico e
    // listar os filmes correspondentes,
    // apresentando título, realizador, ano, duração, idade mínima e classificação.
    // A pesquisa deve ignorar diferenças entre maiúsculas e minúsculas.
    // Se não forem encontrados filmes, informar o utilizador.
    //endregion

    /**
     *
     * @param FILMES
     * @param input
     */
    public static void pesquisarFilme(String FILMES, Scanner input) {
        try {
            File file = new File(FILMES);
            Scanner sc = new Scanner(file);
            boolean flagCabecalho = false;

            System.out.print("Insira genero a pesquisar: ");
            String genero = input.nextLine();
            //gerar cabecalho
            String topo = sc.nextLine();
            String[] cabecalho = topo.split(";");


            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] array = line.split(";");
                if (array[2].equalsIgnoreCase(genero)) {
                    if (!flagCabecalho) {
                        System.out.println(("======================================="));
                        System.out.println(genero);
                        System.out.println(("======================================="));
                        flagCabecalho = true;
                    }

                    System.out.print(array[1] + " * ");

                    //print rest of line
                    for (int i = 3; i < array.length; i++) {
                        System.out.print(cabecalho[i] + " - " + array[i] + " | ");
                    }
                    System.out.println();
                }
            }
            sc.close();
            if (!flagCabecalho) {
                System.out.println(("***************************************"));
                System.out.println((genero + " sem entradas na lista"));
                System.out.println(("***************************************"));
            } else System.out.println(("======================================="));

        } catch (FileNotFoundException exc) {
            System.out.println("no file");
        }

    }

// region CLIENTES4
    //Permitir selecionar uma das três salas.
    // Ler a matriz de ocupação do respetivo CSV e
    // apresentar o mapa, identificando as filas por letras (A, B, C, …)
    // e os lugares por números, a partir de 1.
    // Usar `O` para lugares disponíveis e `X` para lugares ocupados.
    // Apresentar ainda a lotação total,
    // lugares livres, lugares ocupados e
    // taxa de ocupação atual.
    //O - Disponivel | X - Ocupado
    //Lotacao: 48 | Disponiveis: 36 | Ocupados: 12
    //Taxa de ocupacao: 25.00%

    /* 1-WHAT AM I DOING (B03)
     *
     *
     * UNKNOWN DATA?
     * by hand (B01): input ... → output ...
     * corner cases (B02): empty? zero? not found? */

    // endregion
    public static void verSalaMapa(Scanner input) {
        int opcao;
        do {
            System.out.println("\n==================================\n");

            System.out.println("> 1 – Mar | 2 – Terra | 3 – Sol");
            System.out.print("> escolher sala: ");
            opcao = readNumber(input, "Nao e um numero. Tente de novo: ");

            switch (opcao) {
                case (1):
                    auxVisSala(SALAMAR, input);

                    break;
                case (2):
                    auxVisSala(SALATERRA, input);
                    break;
                case (3):
                    auxVisSala(SALASOL, input);
                    break;

                case (0):
                    break;
                default:
                    System.out.println("opcao invalida");
            }

        } while (opcao != 0);
    }

    public static void auxVisSala(String Filepath, Scanner input) {
        int[][] sala = matrixFromCSV(Filepath, ";", false);
        int lugares = 0;
        int total = sala.length * sala[0].length;
        System.out.print("  ");
        for (int r = 1; r < sala[0].length + 1; r++) {
            System.out.print( r + " ");
        }System.out.println();

        for (int r = 0; r < sala.length; r++) {
            //todo BATOTA USAR O CHAR
            char letra = (char) ('A' + r);
            System.out.print(letra + " ");
            for (int c = 0; c < sala[0].length; c++) {
                lugares += sala[r][c];
                if (sala[r][c] == 0) {
                    System.out.print("O ");
                } else System.out.print("X ");
            }
            System.out.println();
        }
        System.out.println("Lotacao: " + total + " | Disponiveis: " + (total - lugares) + " | Ocupados: " + lugares);
        //todo taxa e decencia
    }
}