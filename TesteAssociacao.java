public class TesteAssociacao {
    public static void main(String[] args) {
        Endereco endereco1 = new Endereco("Av. das Flores", 123);
        Endereco endereco2 = new Endereco("Rua dos Cravos", 456);

        Pessoa pessoa1 = new Pessoa("Mariana", 28, endereco1);
        Pessoa pessoa2 = new Pessoa("Lucas", 35, endereco2);

        System.out.println("--- Dados da Pessoa 1 ---");
        pessoa1.mostrarDados();

        System.out.println("\n--- Dados da Pessoa 2 ---");
        pessoa2.mostrarDados();
    }
}