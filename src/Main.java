import com.catalogo.*;

import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class Main {

    public static void main(String[] args) {

        List<Produto> produtos = Arrays.asList(
                new Produto("Teclado", 150.0),
                new Produto("Mouse", 80.0),
                new Produto("Monitor", 1200.0),
                new Produto("Cadeira", 950.0),
                new Produto("Cabo HDMI", 40.0)
        );

        // 🔥 FILTRAR PRODUTOS > 100
        System.out.println("=== Produtos com preço > 100 ===");
        CatalogoService.filtrarProdutosCaros(produtos)
                .forEach(System.out::println);

        // 🔥 ORDENAR POR NOME
        System.out.println("\n=== Produtos ordenados por nome ===");
        CatalogoService.ordenarPorNome(produtos)
                .forEach(System.out::println);

        // 🔥 BUSCAR PRODUTO
        System.out.println("\n=== Buscar Produto ===");

        Optional<Produto> produtoBuscado =
                CatalogoService.buscarProdutoPorNome(produtos, "Teclado");

        produtoBuscado.ifPresentOrElse(
                p -> System.out.println("Encontrado: " + p),
                () -> System.out.println("Produto não encontrado.")
        );
    }
}