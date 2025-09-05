public class TestePessoa {
    public static void main(String[] args) {
        Pessoa pessoa1 = new Pessoa("Ana", 30);
        Pessoa pessoa2 = new Pessoa("Carlos", 25);

        System.out.println("--- Pessoa 1 ---");
        System.out.println("Nome: " + pessoa1.nome);
        System.out.println("Idade: " + pessoa1.idade);

        System.out.println("\n--- Pessoa 2 ---");
        System.out.println("Nome: " + pessoa2.nome);
        System.out.println("Idade: " + pessoa2.idade);
    }
}