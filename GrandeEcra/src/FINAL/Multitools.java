package FINAL;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class Multitools {


    /**
     * reprompts until integer input by user
     *
     * @param input   the scanner to read from
     * @param warning the specific text to output
     * @return the first integer entered
     */
    public static int readNumber(Scanner input, String warning) {
        //loop and half - condicao de parar so se sabe depois de tentar
        while (true) {
            try {
                int number = input.nextInt();
                input.nextLine();
                return number;
            } catch (InputMismatchException exc) {
                System.out.print(warning);
                input.nextLine();
            }
        }
    }

    /**
     * reprompts until S or N input by user, case insensitive
     *
     * @param input   the scanner to read from
     * @param warning the specific text to output
     * @return False for N True for S
     */
    public static boolean yesNoSelector(Scanner input, String warning) {
        while (true) {

            String answer = input.next();
            input.nextLine();

            if (answer.equalsIgnoreCase("S")) {
                return true;
            }
            if (answer.equalsIgnoreCase("N")) {
                return false;
            } else System.out.print(warning);
        }
    }


    //region PRINTFILE CONSTRUCTIO
    //what am i doig, what form:
    //get filepath signal it as file, give it to new scanner, in repetition structure ask  hasNextLine and print it, until false. then close scanner
    //defensive: try catch FileNotFoundException exc
    //data: external data what enters, what leaves
    // enters the filepath and the warning | console print
    //internal data From input to compute and from compute to output
    //each line of file
    // online value is read, computed and forgot <---
    // offline
    /* Input */
    /* Compute */
    /* Output */
    //endregion

    /**
     * Prints a file on the console
     *
     * @param filePath - caminho para o ficheiro a imprimir
     * @param warning  -  the specific text to output
     * @throws FileNotFoundException exc in console
     */
    public static void printFile(String filePath, String warning) {


        //Referência (classes): a variável guarda o endereço de um objeto import java.io.File;
        // é onde a informação que o File à esquerda da atribuição é uma variável
        try {
            File file = new File(filePath);
            //cria um ""objeto do  java.io (import necessario) chamado Scanner"" que aponta um caminho
            //e atribui à variável chamada sc//
            Scanner sc = new Scanner(file);

            //enquanto objecto sc responder true ao metodo has next line,
            //atribui valor do metodo nextline sobre o objecto sc à variavel local tipo string linha
            //sout linha

            while (sc.hasNextLine()) {
                String line = sc.nextLine();
                System.out.println(line);
            }
            sc.close();

        } catch (FileNotFoundException exc) {
            System.out.println(warning);
        }


    }

//region *******************************************************text counting TOOLS

//endregion

    /**
     * For any text file, counts number of lines, option of excluding first.
     *
     * @param filePath  write filepath
     * @param hasHeader true excludes first line, false counts all
     * @return number of rows, file exception with message, -1 for faulty content
     */
    public static int countRowsFile(String filePath, boolean hasHeader) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);
            int totalRows = 0;
            //defensive 000 | reads conditions left to right
            if (hasHeader == true && sc.hasNextLine()) {
                sc.nextLine();
            }
            while (sc.hasNextLine()) {
                sc.nextLine();
                totalRows++;
            }
            sc.close();
            return totalRows;

        } catch (FileNotFoundException exc) {
            System.out.println("no file");
            return -1; //flag
        }


    }

    /**
     * For structured text: counts text separated by user chosen separator
     *
     * @param filePath  write filepath
     * @param separator write correct separator for file
     * @return number of columns, file exception with message, -1 for faulty content
     */
    //todo could-do, separator wrong
    public static int countColumnsFile(String filePath, String separator) {
        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);
            String line = sc.nextLine();
            String[] array = line.split(separator);
            sc.close();
            int totalColumns = array.length;
            return totalColumns;

        } catch (FileNotFoundException exc) {
            System.out.println("no file");
            return -1; //flag
        }
    }

//region *******************************************************matrix TOOLS

    //endregion

    /**
     * turns structured numeric text into matrix
     * @param filePath
     * @param separator
     * @param hasHeader
     * @return a grid to store on a variable
     */

    public static int[][] matrixFromCSV(String filePath, String separator, boolean hasHeader) {
        int countRows = countRowsFile(filePath, hasHeader);
        int countCols = countColumnsFile(filePath, separator);
        if (countCols <= 0 || countRows <= 0) {
            return null;
        } // insted of trycatch raia

        int[][] matrix = new int[countRows][countCols];

        try {
            File file = new File(filePath);
            Scanner sc = new Scanner(file);
            for (int r = 0; r < countRows; r++) {
                String line = sc.nextLine();
                String[] parts = line.split(separator);
                for (int c = 0; c < countCols; c++) {
                    matrix[r][c] = Integer.parseInt(parts[c]);
                }
            }
            sc.close();
            return matrix;
        } catch (FileNotFoundException exc) {
            return null;
        }


    }

}