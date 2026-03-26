public class Main {
    public static void moverVeiculo(Veiculo veiculo) {
        veiculo.mover();
    }

    public static void main(String[] args) {
        Veiculo carro = new Carro();
        Veiculo bicicleta = new Bicicleta();

        System.out.println("Testando Carro:");
        moverVeiculo(carro);

        System.out.println("Testando Bicicleta:");
        moverVeiculo(bicicleta);
    }
}