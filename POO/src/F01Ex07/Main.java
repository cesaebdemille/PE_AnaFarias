package F01Ex07;

public class Main {
    public static void main(String[] args) {

        Aluno tobias = new Aluno("Tobias", 17, "tobi@uj.pt", "UVF", 15);
        Aluno alfredo = new Aluno("Alfredo", 17, "alf@uj.pt", "UVF", 7.5);

        System.out.println(tobias.getIdade());
        tobias.felizAniversario();
        System.out.println(tobias.getIdade());

//        tobias.setMedia(15);
//        System.out.println(tobias.getMedia());

        if (tobias.situacaoAprovacao()) System.out.println(tobias.getNome()+" aprovado");
        else System.out.println(tobias.getNome()+" reprovado");
        if (alfredo.situacaoAprovacao()) System.out.println(alfredo.getNome()+" aprovado");
        else System.out.println(alfredo.getNome()+" reprovado");

    }
}
