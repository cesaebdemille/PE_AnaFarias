package F01Ex06;

public class Livro {

//    Livro com o seguintes atributos: 
//    título, autor, categoria, número de páginas e ISBN.
//    Crie um método chamado exibirDetalhes( ) 
//    que imprime na consola todos os atributos do livro.

private     String titulo;
private     String autor;
private     String categoria;
private     int numeroPaginas;
private     String isbn;

    public Livro(String titulo, String autor, String categoria, int numeroPaginas, String isbn) {
        this.titulo = titulo;
        this.autor = autor;
        this.categoria = categoria;
        this.numeroPaginas = numeroPaginas;
        this.isbn = isbn;
    }

    public String getTitulo() {
        return titulo;
    }

    public void setTitulo(String titulo) {
        this.titulo = titulo;
    }

    public String getAutor() {
        return autor;
    }

    public void setAutor(String autor) {
        this.autor = autor;
    }

    public String getCategoria() {
        return categoria;
    }

    public void setCategoria(String categoria) {
        this.categoria = categoria;
    }

    public int getNumeroPaginas() {
        return numeroPaginas;
    }

    public void setNumeroPaginas(int numeroPaginas) {
        this.numeroPaginas = numeroPaginas;
    }

    public String getIsbn() {
        return isbn;
    }

    public void setIsbn(String isbn) {
        this.isbn = isbn;
    }

    public void exibirDetalhes( ){
        System.out.println(titulo);
        System.out.println(autor);
        System.out.println(categoria);
        System.out.println(numeroPaginas);
        System.out.println(isbn);
        System.out.println(" ");
    }


}
