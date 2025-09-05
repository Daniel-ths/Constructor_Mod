public class TesteCarro {
    public static void main(String[] args) {
        Carro meuCarro = new Carro("Toyota", 2023);

        System.out.println("--- Informações do Carro ---");
        System.out.println("Marca: " + meuCarro.getMarca());
        System.out.println("Ano: " + meuCarro.getAno());
    }
}