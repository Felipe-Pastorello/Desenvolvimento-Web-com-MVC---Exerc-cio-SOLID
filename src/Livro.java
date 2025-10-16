public class Livro extends Publicacao {
    private String autor;

    public Livro(String titulo, String autor, int numero, String genero) {
        super(titulo, genero, numero);
        this.autor = autor;
    }

    public String getAutor() { return autor; }
    public void setAutor(String autor) { this.autor = autor; }

    @Override
    public String toString() {
        return "Livro: " + getTitulo() + " - " + getGenero() +
                " | Autor: " + autor + " | Código: " + getNumero() +
                (isDisponivel() ? " (Disponível)" : " (Indisponível)");
    }
}


