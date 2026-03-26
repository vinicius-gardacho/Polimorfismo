public abstract class Veiculo {
    public abstract void mover();
}

class Carro extends Veiculo {
    @Override
    public void mover() {
        System.out.println("Carro se movendo com motor.");
    }
}

class Bicicleta extends Veiculo {
    @Override
    public void mover() {
        System.out.println("Bicicleta se movendo com pedais.");
    }
}