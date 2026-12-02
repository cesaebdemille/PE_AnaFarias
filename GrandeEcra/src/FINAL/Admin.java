package FINAL;

import java.io.File;
import java.io.FileNotFoundException;
import java.io.PrintWriter;
import java.util.Scanner;

import static FINAL.FilePaths.*;
import static FINAL.Multitools.*;

public class Admin {


    /**
     * asks user´s name and password,if no match in FilePaths.ADMIN prints message
     *
     * @param input main's keyboard Scanner (shared; not closed here)
     * @return True if match exists, false if no match or file missing
     */


    public static boolean validAdmin(Scanner input) {

        try {
            File admin = new File(ADMIN);
            Scanner sc = new Scanner(admin);
            String line = "";

            System.out.print("Insira o nome: ");
            String name = input.nextLine();
            //boolean flag strategy
            boolean flag = false;

            while (sc.hasNextLine()) {
                line = sc.nextLine();
                String[] words = line.split(";");
                if (name.equals(words[0])) {
                    System.out.print("Insira a password: ");
                    String pass = input.nextLine();
                    if (pass.equals(words[1])) {
                        flag = true;
                    }
                }
            }
            if (!flag) System.out.print("Credenciais invalidas");
            sc.close();
            return flag;

        } catch (FileNotFoundException exc) {
            System.out.println("indisponivel");
        }
        return false;
        //no file no flag - it s false the same
    }

    //data: external data what enters, what leaves
    //nota: primitivas devolvem valores, objectos devolvem enderecos
    // stack (o nome) and heap (o new); o scanner esta vivo n main

    /**
     * Shows Client Menu Area Options and executes chosen option
     *
     * @param input main's keyboard Scanner (shared; not closed here)
     */

    public static void menuAdmin(Scanner input) {

        int opcao;

        do {
            System.out.println("1 - Consultar ficheiros");
            System.out.println("2 - Estatisticas gerais de vendas");
            System.out.println("3 - Receita por sala");
            System.out.println("4 - Receita por filme");
            System.out.println("5 - Top 3 filmes com maior receita");
            System.out.println("6 - Resetar lotacao de uma sala");
            System.out.println("0 - Voltar");
            System.out.print("\nOpção: ");
            opcao = readNumber(input, "Nao e um numero. Tente de novo: ");

            switch (opcao) {
                case (1):
                    consultarFicheiros(input);
                    break;
                case (2):
                    statsGeralVendas(BILHETES);
                    break;
                case (3):
                    receitasSala(BILHETES);
                    break;
                case (4):
                    receitasFilme(BILHETES, input);
                    break;
                case (5):
                    System.out.println("5");
                    break;
                case (6):
                    resetLotacaoSala(input);
                    break;
                case (0):
                    break;
                default:
                    System.out.println("opcao invalida");
            }

        } while (opcao != 0);

    }


    /**
     * Shows Admin Menu Area Options and executes chosen option
     *
     * @param input
     */
    public static void consultarFicheiros(Scanner input) {
        // TODO non boolean login

        int opcao;

        do {
            System.out.println("\n==================================\n");
            System.out.println("1 - Credenciais");
            System.out.println("2 - Bilhetes");
            System.out.println("3 - Filmes");
            System.out.println("4 - Quiz");
            System.out.println("5 - Sala Mar");
            System.out.println("6 - Sala Terra");
            System.out.println("7 - Sala Sol");
            System.out.println("8 - Cartaz");
            System.out.println("9 - Copyright");
            System.out.println("0 - Voltar");
            opcao = readNumber(input, "Nao e um numero. Tente de novo: ");
            System.out.println("\n==================================\n");

            switch (opcao) {
                case (1):
                    System.out.print("Insira a password: ");
                    // TODO

                    break;
                case (2):
                    printFile(BILHETES, "indisponivel");
                    break;
                case (3):
                    printFile(FILMES, "indisponivel");
                    break;
                case (4):
                    printFile(QUIZ, "indisponivel");
                    break;
                case (5):
                    printFile(SALAMAR, "indisponivel");
                    break;
                case (6):
                    printFile(SALATERRA, "indisponivel");
                    break;
                case (7):
                    printFile(SALASOL, "indisponivel");
                    break;
                case (8):
                    printFile(CARTAZ, "indisponivel");
                    break;
                case (9):
                    printFile(COPY, "indisponivel");
                    break;
                case (0):
                    break;
                default:
                    System.out.println("opcao invalida");
            }

        } while (opcao != 0);

    }

// region ADMIN 2
    /* 1-WHAT AM I DOING (B03)
     * consult csv file to print number of tickets, total price and average ticket price
     * by hand (B01): input FilePaths.BILHETES → output print
     *
     * corner cases (B02): zero, no file */

    /* 2 DATA (F01)
     * enters:  file
     * leaves: void print
     * on-line

    /* 3-STEPS, top level (C03) - big leaps, no detail - repeat block XXXX
     *
     * Steps are blind. only communicate through variables (F06)
     *  Input  -> counter = bilhetes, sum of lines col 10 = total
     *    Compute: media = total/bilhetes
     *    Output: sout all 3 or error of 0
     *
     *  Input (brings data):   file
     *    Compute: try catch
     *    Output:  print error
     *
     *    CODE NOW? (C01)
     * simple code | sequence | case analysis | loop | KNOWN PATTERN (H04) */

    /* 4. IF A LOOP (I01 "smell a loop, write it down")
     *    (I05): body → stop → start → after → edges
     * try
     * make file
     * make scanner
     * next line skip header
     *      initialize tickets at 0
     *      initialize sumvalue at 0
     *while file.hasNextLine
     *          read line -
     * inicialize valueCATCH[] to hold line - split line by separator
     * THIS CASE sumvalue = last of lenght sumvalur += Double.parseDouble(valueCATCH[valueCATCH.lenght-1]) or [10]
     *sum++
     * end loop
     * close scanner
     *if else to Print all 3 or error
     * catch
     * file minssing
     *
     *    stop: count | sentinel |  flag | loop-and-a-half (I21) */
    /* WARNINGS
    /* CHEATSHEET PATTERNS
     *  counter - how many ----- on-line
     *  accumulator - sum of ----- on-line
     *  max / min - best so far ----- on-line
     *  flag - did X ever happen ----- on-line
     *  search - stop when found
     *  sentinel - "stop-by-oddity" (user decided OR absurd to real data)
     *       unknown leght at start MOSTFAMOUS inicialize at 0
     *  loop-and-a-half - stop is known only after trying
     *     stop condition is nested in an infinite while
     */
// endregion
    public static void statsGeralVendas(String filePath) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);
            sc.nextLine();

            double[] vendasTotal = new double[2];


            while (sc.hasNextLine()) {
                //todo candidata
                String line = sc.nextLine();
                String[] array = line.split(";");
                vendasTotal[0]++;
                vendasTotal[1] += Double.parseDouble(array[10]);
            }
            sc.close();
            double media = 0;
            if (vendasTotal[0] != 0) {
                media = vendasTotal[1] / vendasTotal[0];
            }

            System.out.println("\n=======================================\n");
            System.out.printf("Total de bilhetes vendidos: %.0f%n", vendasTotal[0]);
            System.out.printf("Receita total: %.2f € EUR%n", vendasTotal[1]);
            System.out.printf("Valor medio por bilhete: %.2f EUR%n", media);

            System.out.println("\n=======================================\n");

        } catch (FileNotFoundException exc) {
            System.out.println("no file");
            //oops  (ArithmeticException exc)
        }
    }

// region ADMIN3
    /* 1-WHAT AM I DOING (B03)
     *Para cada uma das três salas,
     * número de bilhetes vendidos e o valor total faturado.
     * Incluir salas sem vendas, com valores a zero.
     *[SALA][COUNT][SUM]
     * KNOWN: SALA
     * UNKNOWN DATA? NUMBER OF APPEAR OF NAME
     * by hand (B01): input CSV, each line Find NAME T i++ storeSum += → output 3X[SALA][COUNT][SUM]
     * corner cases (B02):zero  */

    /* 2 DATA (F01)
     * enters:  file
     * leaves:  print
     * UNKNOWN DATA?
     * off-line? SALA[3]x3
     *     on-line:
     *

    /* 3-STEPS, top level (C03) - big leaps, no detail - repeat block XXXX
     *
     * Steps are blind. only communicate through variables (F06)
     *  Input (lands on a variable):   file  var XXXX
     *    Compute: XXXX =
     *    Output:  print, return, write to a file
     *
     *  Input (brings data):   keyboard -  file - parameter -> var XXXX
     *    Compute: XXXX =
     *    Output:  print, return, write to a file
     *
     *    CODE NOW? (C01)
     * simple code | sequence | case analysis | loop | KNOWN PATTERN (H04) */
    /* 4. IF A LOOP (I01 "smell a loop, write it down")
     *    (I05): body → stop → start → after → edges
     *    stop: count | sentinel |  flag | loop-and-a-half (I21) */
/* 5. 5 FUNCTION? (H07 many short > 1 big)
 * HEADER (D19): does what + returns what, IN TERMS OF params
 * type Void, Primitives, reference (Strings, Arrays, Objects) (F06)
/* WARNINGS
/* CHEATSHEET PATTERNS
 *  counter - how many ----- on-line
 *  accumulator - sum of ----- on-line
 *  max / min - best so far ----- on-line
 *  flag - did X ever happen ----- on-line
 *  search - stop when found
 *  sentinel - "stop-by-oddity" (user decided OR absurd to real data)
 *       unknown leght at start MOSTFAMOUS inicialize at 0
 *  loop-and-a-half - stop is known only after trying
 *     stop condition is nested in an infinite while
 */
    // endregion
    public static void receitasSala(String filePath) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);
            sc.nextLine();

            double[] mar = new double[2];
            double[] sol = new double[2];
            double[] terra = new double[2];

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] array = line.split(";");
                if (array[6].equalsIgnoreCase("Mar")) {
                    mar[0]++;
                    mar[1] += Double.parseDouble(array[10]);
                } else if (array[6].equalsIgnoreCase("Sol")) {
                    sol[0]++;
                    sol[1] += Double.parseDouble(array[10]);
                } else if (array[6].equalsIgnoreCase("Terra")) {
                    terra[0]++;
                    terra[1] += Double.parseDouble(array[10]);
                }
            }
            sc.close();
            System.out.println("\n=======================================\n");
            System.out.printf("Sala Mar: %.0f bilhetes, %.2f € total%n", mar[0], mar[1]);
            // interpolation|formating - specifier % precision .2 f converson character floating point  (string with placeholdes, variables)
            System.out.printf("\nSala Sol: %.0f bilhetes, %.2f € total%n", sol[0], sol[1]);
            System.out.printf("\nSala Terra: %.0f bilhetes, %.2f € total%n", terra[0], terra[1]);
            System.out.println("\n=======================================\n");

        } catch (FileNotFoundException exc) {
            System.out.println("no file");
        }
    }
// region ADMIN4
    /* 1-WHAT AM I DOING (B03)
     *SOLICITAR título de um filme e
     * apresentar a quantidade de bilhetes vendidos e a
     * receita total associada ao filme.
     * Caso não existam  informar o utilizador.
     *BOSS-FILM
     * UNKNOWN DATA?
     * by hand (B01): input Scanner → output void PRINT
     * corner cases (B02):  not found? */
//filme=5, sala=6, valor=10.
/* WARNINGS

    // endregion


// region ADMIN 5

    //Calcular a receita total de cada filme
    // RANK três filmes com maior faturação, decrescente.
    // Para cada filme, imprimir o
    // título,
    // número de bilhetes vendidos e
    // receita total.
    // Em caso de empate,
    // ordenar pelo título (ordem alfabética).
    // Se existirem menos de três filmes com vendas?,
    // apresentar apenas os existentes.

    /* 1-WHAT AM I DOING (B03)
     *[EachFilm][how many times][value sum]
     * RANK  3 > value sum
     * if [RANK [RANK1 = RANK2]] SORT BY NAME ABC
     * UNKNOWN DATA? howManyFilms
     * by hand (B01): input ... → output ...
     * corner cases (B02): empty? zero? not found? <3 just existing films */

    /* 2 DATA (F01)
     * enters:  file / keyboard / parameter
     * leaves:  print / file / return
     * UNKNOWN DATA?
     * on-line or off-line? dec PER DATA, not p/program (B10 on-line Pref)
     *     on-line:  <data> read, used, forgotten
     *     off-line: <data> kept in because re-use or forward ... */

    /* 3-STEPS, top level (C03) - big leaps, no detail - repeat block XXXX
     *
     * Steps are blind. only communicate through variables (F06)
     *  Input (lands on a variable):   keyboard -  file - parameter -> var XXXX
     *    Compute: XXXX =
     *    Output:  print, return, write to a file
     *
     *  Input (brings data):   keyboard -  file - parameter -> var XXXX
     *    Compute: XXXX =
     *    Output:  print, return, write to a file
     *
     *    CODE NOW? (C01)
     * simple code | sequence | case analysis | loop | KNOWN PATTERN (H04) */
    /* 4. IF A LOOP (I01 "smell a loop, write it down")
     *    (I05): body → stop → start → after → edges
     *    stop: count | sentinel |  flag | loop-and-a-half (I21) */
/* 5. 5 FUNCTION? (H07 many short > 1 big)
 * HEADER (D19): does what + returns what, IN TERMS OF params
 * type Void, Primitives, reference (Strings, Arrays, Objects) (F06)
/* WARNINGS
/* CHEATSHEET PATTERNS
 *  counter - how many ----- on-line
 *  accumulator - sum of ----- on-line
 *  max / min - best so far ----- on-line
 *  flag - did X ever happen ----- on-line
 *  search - stop when found
 *  sentinel - "stop-by-oddity" (user decided OR absurd to real data)
 *       unknown leght at start MOSTFAMOUS inicialize at 0
 *  loop-and-a-half - stop is known only after trying
 *     stop condition is nested in an infinite while
 */
    // endregion
    public static void receitasFilme(String filePath, Scanner input) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);
            sc.nextLine();

            double[] filmStats = new double[2];
            System.out.print("Insira filme a pesquisar: ");
            String filme = input.nextLine();

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] array = line.split(";");
                if (array[5].equalsIgnoreCase(filme)) {
                    filmStats[0]++;
                    filmStats[1] += Double.parseDouble(array[10]);
                }
            }
            sc.close();

            if (filmStats[0] == 0) {
                System.out.println("\n***************************************");
                System.out.println("         FILME NAO ENCONTRADO");
                System.out.println("***************************************\n");
            } else {
                System.out.println("\n=======================================\n");
                System.out.printf("%s%n %.0f bilhetes%n,%.2f EUR%n", filme, filmStats[0], filmStats[1]);
                System.out.println("\n=======================================\n");
            }
        } catch (FileNotFoundException exc) {
            System.out.println("no file");
        }
    }

    // region ADMIN5
/* 1-WHAT AM I DOING (B03)
 *receita total de cada filme RANK três filmes com maior faturação, decrescente.
  Para cada filme, imprimir o título, número de bilhetes vendidos
   receita total.
   Em caso de empate, ordenar pelo título (ordem alfabética).
   Se existirem menos de três filmes com vendas, apresentar apenas os existentes.
 *
 * UNKNOWN DATA?
 * by hand (B01): input ... → output ...
 * corner cases (B02): empty? zero? not found? */
//endregion
    //todo
    public static void topReceitas(String filePath) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);
            sc.nextLine();
            String filme = "0";
            double[] filmStats = new double[2];
            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                String[] array = line.split(";");
                if (array[5].equalsIgnoreCase(filme)) {
                    filmStats[0]++;
                    filmStats[1] += Double.parseDouble(array[10]);
                }
            }
            sc.close();

            if (filmStats[0] == 0) {
                System.out.println("\n***************************************");
                System.out.println("***************************************\n");
            } else {
                System.out.println("\n=======================================\n");
                System.out.println("\n=======================================\n");
            }
        } catch (FileNotFoundException exc) {
            System.out.println("no file");
        }
    }

//region ADMIN6
//Ler a matriz do ficheiro correspondente à sala selecionada.
//- Colocar todos os seus elementos a 0, mantendo as dimensões originais.
//uardar a matriz no mesmo ficheiro CSV, substituindo a ocupação anterior.
//Apresentar a quantidade de lugares libertados e uma mensagem de sucesso.
// Se a operação não for confirmada, não alterar o ficheiro.


    //endregion
    public static void resetLotacaoSala(Scanner input) {
        int opcao;
        do {
            System.out.println("\n==================================\n");

            System.out.println("> 1 – Mar | 2 – Terra | 3 – Sol");
            System.out.print("> Sala a resetar: ");
            opcao = readNumber(input, "Nao e um numero. Tente de novo: ");

            switch (opcao) {
                case (1):
                    AUXresetLotacaoSala(SALAMAR, input);

                    break;
                case (2):
                    AUXresetLotacaoSala(SALATERRA, input);
                    break;
                case (3):
                    AUXresetLotacaoSala(SALASOL, input);
                    break;

                case (0):
                    break;
                default:
                    System.out.println("opcao invalida");
            }

        } while (opcao != 0);
    }

    /**
     * TENTATIVA  REFACTOR
     * @param Filepath
     * @param input
     */
    public static void AUXresetLotacaoSala(String Filepath, Scanner input) {
        try {
            int[][] sala = matrixFromCSV(Filepath, ";", false);
            System.out.println("> Confirma a reposicao da lotacao? (S/N): ");
            boolean escolha = yesNoSelector(input, "Escolha S ou N: ");
            int lugares = 0;
            if (!escolha) {
                return;
            }
            for (int r = 0; r < sala.length; r++) {
                for (int c = 0; c < sala[r].length; c++) {
                    lugares += sala[r][c];
                }
            }
            int[][] reset = new int[sala.length][sala[0].length];
            PrintWriter pw = new PrintWriter(Filepath);
            for (int r = 0; r < reset.length; r++) {
                for (int c = 0; c < reset[r].length; c++) {
                    pw.print(reset[r][c]);
                    if (c < reset[r].length - 1) {
                        pw.print(";");
                    }
                }
                pw.println();
            }
            pw.close();
            System.out.println("lugares libertos: " + lugares);
        } catch (FileNotFoundException exc) {
            System.out.println("gravacao sem sucesso");
        }


    }


}


//    public static void main(String[] args) {
//
//    }




