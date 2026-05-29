
import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        
        List<ItemBiblioteca> biblioteca = new ArrayList<>();

        biblioteca.add(new Livro("O Senhor dos Anéis", "J.R.R. Tolkien", 1200));
        biblioteca.add(new Revista("National Geographic", "Vários Autores", 150));

        System.out.println("--- Acervo da Biblioteca ---");
        
        
        for (ItemBiblioteca item : biblioteca) {
            item.exibirDetalhes(); 
        }
    }
}