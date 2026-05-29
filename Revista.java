public class Revista extends ItemBiblioteca {
    private int edicao;

    public Revista(String titulo, String autor, int edicao) {
        super(titulo, autor);
        this.edicao = edicao;
    }

    @Override
    public void exibirDetalhes() {
        System.out.println("REVISTA: " + getTitulo() + " | Autor: " + getAutor() + " | Edição: " + edicao);
    }
}