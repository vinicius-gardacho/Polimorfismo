package Atividade3;

import java.util.ArrayList;
import java.util.List;

public class Main {
    public static void main(String[] args) {
        List<Produto> produtos = new ArrayList<>();

        produtos.add(new Produto("Arroz", 5.50, 10));
        produtos.add(new Produto("Feijão", 4.20, 5));
        produtos.add(new Produto("Macarrão", 3.00, 8));

        for (Produto produto : produtos) {
            System.out.println(produto);
        }
    }
}