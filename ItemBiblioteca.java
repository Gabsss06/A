public abstract class ItemBiblioteca {
    
    private String titulo;
    private String autor;

    public ItemBiblioteca(String titulo, String autor) {
        this.titulo = titulo;
        this.autor = autor;
    }

    
    public abstract void exibirDetalhes();

    
    public String getTitulo() { return titulo; }
    public String getAutor() { return autor; }
}