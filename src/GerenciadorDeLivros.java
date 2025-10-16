import java.util.ArrayList;
import java.util.List;

public class GerenciadorDeLivros implements IGerenciadorDeLivros {
    private List<Livro> livros = new ArrayList<>();

    @Override
    public void adicionarLivro(Livro livro) {
        livros.add(livro);
    }

    @Override
    public List<Livro> listarLivros() {
        return livros;
    }

    @Override
    public Livro buscarPorTitulo(String titulo) {
        for (Livro l : livros) {
            if (l.getTitulo().equalsIgnoreCase(titulo)) {
                return l;
            }
        }
        return null;
    }

    @Override
    public void removerLivro(String titulo) {
        livros.removeIf(l -> l.getTitulo().equalsIgnoreCase(titulo));
    }
}
