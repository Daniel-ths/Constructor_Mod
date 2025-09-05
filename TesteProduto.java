public class TesteProduto {
    public static void main(String[] args) {
        Produto produto1 = new Produto();
        produto1.setNome("Notebook");

        System.out.println("Tentando atribuir preço válido (R$ 3500.00)...");
        produto1.setPreco(3500.00);
        System.out.println("Produto: " + produto1.getNome() + ", Preço: R$ " + produto1.getPreco());

        System.out.println();

        System.out.println("Tentando atribuir preço inválido (R$ -100.00)...");
        produto1.setPreco(-100.00);
        System.out.println("Produto: " + produto1.getNome() + ", Preço: R$ " + produto1.getPreco());
    }
}