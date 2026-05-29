public class Livro extends ItemBiblioteca {
    private int paginas;

    public Livro(String titulo, String autor, int paginas) {
        super(titulo, autor); 
        this.paginas = paginas;
    }

    @Override 
    public void exibirDetalhes() {
        System.out.println("LIVRO: " + getTitulo() + " | Autor: " + getAutor() + " | Páginas: " + paginas);
    }
}