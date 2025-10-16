import java.util.List;

public interface IGerenciadorDeLivros {
    void adicionarLivro(Livro livro);
    List<Livro> listarLivros();
    Livro buscarPorTitulo(String titulo);
    void removerLivro(String titulo);
}
