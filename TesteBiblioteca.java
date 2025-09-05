public class TesteBiblioteca {
    public static void main(String[] args) {
        Biblioteca minhaBiblioteca = new Biblioteca(5);

        minhaBiblioteca.adicionarLivro(new Livro("O Senhor dos Anéis", "J.R.R. Tolkien"));
        minhaBiblioteca.adicionarLivro(new Livro("1984", "George Orwell"));
        minhaBiblioteca.adicionarLivro(new Livro("Dom Quixote", "Miguel de Cervantes"));
        
        minhaBiblioteca.mostrarLivros();

        minhaBiblioteca.emprestarLivro("1984");
        
        minhaBiblioteca.emprestarLivro("1984");

        minhaBiblioteca.mostrarLivros();
        
        minhaBiblioteca.devolverLivro("1984");

        minhaBiblioteca.mostrarLivros();
    }
}