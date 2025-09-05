public class TesteConta {
    public static void main(String[] args) {
        ContaBancaria minhaConta = new ContaBancaria(12345, 500.0);

        System.out.println("Saldo inicial: R$ " + minhaConta.getSaldo());

        minhaConta.depositar(200.0);
        System.out.println("Saldo após depósito: R$ " + minhaConta.getSaldo());

        minhaConta.sacar(150.0);
        System.out.println("Saldo após saque: R$ " + minhaConta.getSaldo());

        minhaConta.sacar(1000.0);
        System.out.println("Saldo final: R$ " + minhaConta.getSaldo());
    }
}