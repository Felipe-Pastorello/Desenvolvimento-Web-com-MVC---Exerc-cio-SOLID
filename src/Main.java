public class Main {
    public static void main(String[] args) {
        IGerenciadorDeLivros gerLivros = new GerenciadorDeLivros();
        GerenciadorDeEmprestimos gerEmp = new GerenciadorDeEmprestimos(gerLivros);

        Livro l1 = new Livro("Clean Code", "Robert C. Martin", 554329, "Tecnologia");
        Livro l2 = new Livro("O Programador Pragmático", "Andrew Hunt", 647290, "Tecnologia");

        gerLivros.adicionarLivro(l1);
        gerLivros.adicionarLivro(l2);

        System.out.println("📚 Livros disponíveis:");
        gerLivros.listarLivros().forEach(System.out::println);

        Aluno aluno = new Aluno("Felipe", 32145);

        System.out.println("\n➡️ Tentando emprestar 'Clean Code'...");
        gerEmp.emprestarLivro(aluno, "Clean Code");

        System.out.println("\n📚 Livros após empréstimo:");
        gerLivros.listarLivros().forEach(System.out::println);

        System.out.println("\n🔁 Devolvendo 'Clean Code'...");
        gerEmp.devolverLivro(aluno, "Clean Code");

        System.out.println("\n📚 Livros após devolução:");
        gerLivros.listarLivros().forEach(System.out::println);
    }
}