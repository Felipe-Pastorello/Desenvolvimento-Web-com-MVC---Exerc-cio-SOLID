public class GerenciadorDeEmprestimos {
    private IGerenciadorDeLivros gerenciadorDeLivros;

    // Injeção de dependência via construtor
    public GerenciadorDeEmprestimos(IGerenciadorDeLivros gerenciadorDeLivros) {
        this.gerenciadorDeLivros = gerenciadorDeLivros;
    }

    public void emprestarLivro(Aluno aluno, String titulo) {
        Livro livro = gerenciadorDeLivros.buscarPorTitulo(titulo);
        if (livro == null) {
            System.out.println("Livro não encontrado!");
            return;
        }

        if (livro.isDisponivel()) {
            livro.setDisponivel(false);
            System.out.println("Empréstimo realizado com sucesso!");
            System.out.println("Aluno: " + aluno.getNome());
            System.out.println("Livro: " + livro.getTitulo());
        } else {
            System.out.println("Livro já está emprestado!");
        }
    }

    public void devolverLivro(Aluno aluno, String titulo) {
        Livro livro = gerenciadorDeLivros.buscarPorTitulo(titulo);
        if (livro != null && !livro.isDisponivel()) {
            livro.setDisponivel(true);
            System.out.println("Devolução realizada por " + aluno.getNome() + ": " + livro.getTitulo());
        } else {
            System.out.println("Livro não estava emprestado ou não existe!");
        }
    }
}
