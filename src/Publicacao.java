public class Publicacao {
    protected String titulo;
    protected String genero;
    protected int numero;
    protected boolean disponivel;

    public Publicacao(String titulo, String genero, int numero) {
        this.titulo = titulo;
        this.genero = genero;
        this.numero = numero;
        this.disponivel = true;
    }

    public String getTitulo() {
        return titulo;
    }
    public String getGenero() {
        return genero;
    }
    public int getNumero() {
        return numero;
    }
    public boolean isDisponivel() {
        return disponivel;
    }

    public void setDisponivel(boolean disponivel) {
        this.disponivel = disponivel;
    }

    @Override
    public String toString() {
        return titulo + " - " + genero + " (Código: " + numero + ")";
    }
}
