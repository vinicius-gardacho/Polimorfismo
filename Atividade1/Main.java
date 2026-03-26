import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Forma> formas = new ArrayList<>();

        formas.add(new Retangulo(5, 10)); // área = 50
        formas.add(new Circulo(3)); // área ≈ 28.27
        formas.add(new Retangulo(2, 4)); // área = 8
        formas.add(new Circulo(5)); // área ≈ 78.54

        double somaAreas = 0;
        for (Forma forma : formas) {
            somaAreas += forma.area();
        }

        System.out.println("Soma das áreas: " + somaAreas);
    }
}