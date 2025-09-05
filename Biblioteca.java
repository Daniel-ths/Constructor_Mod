public class Biblioteca {
    private Livro[] acervo;
    private int contador;

    public Biblioteca(int capacidade) {
        this.acervo = new Livro[capacidade];
        this.contador = 0;
    }

    public void adicionarLivro(Livro livro) {
        if (contador < acervo.length) {
            acervo[contador] = livro;
            contador++;
            System.out.println("Livro '" + livro.getTitulo() + "' adicionado à biblioteca.");
        } else {
            System.out.println("Biblioteca cheia! Não foi possível adicionar o livro.");
        }
    }

    private Livro buscarLivro(String titulo) {
        for (int i = 0; i < contador; i++) {
            if (acervo[i].getTitulo().equalsIgnoreCase(titulo)) {
                return acervo[i];
            }
        }
        return null;
    }

    public void emprestarLivro(String titulo) {
        Livro livro = buscarLivro(titulo);
        if (livro != null) {
            if (livro.isDisponivel()) {
                livro.emprestar();
                System.out.println("Livro '" + titulo + "' emprestado com sucesso.");
            } else {
                System.out.println("Livro '" + titulo + "' já está emprestado.");
            }
        } else {
            System.out.println("Livro '" + titulo + "' não encontrado na biblioteca.");
        }
    }

    public void devolverLivro(String titulo) {
        Livro livro = buscarLivro(titulo);
        if (livro != null) {
            livro.devolver();
            System.out.println("Livro '" + titulo + "' devolvido com sucesso.");
        } else {
            System.out.println("Livro '" + titulo + "' não encontrado para devolução.");
        }
    }

    public void mostrarLivros() {
        System.out.println("\n--- Acervo da Biblioteca ---");
        for (int i = 0; i < contador; i++) {
            String status = acervo[i].isDisponivel() ? "Disponível" : "Emprestado";
            System.out.println("- " + acervo[i].getTitulo() + " por " + acervo[i].getAutor() + " (" + status + ")");
        }
        System.out.println("----------------------------\n");
    }
}