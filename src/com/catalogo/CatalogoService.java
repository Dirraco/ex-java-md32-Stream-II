package com.catalogo;

import java.util.List;
import java.util.Optional;
import java.util.Comparator;
import java.util.stream.Collectors;

public class CatalogoService {

    // 🔥 1 - Filtrar produtos > 100
    public static List<Produto> filtrarProdutosCaros(List<Produto> produtos) {

        return produtos.stream()
                .filter(p -> p.getPreco() > 100)
                .collect(Collectors.toList());
    }

    // 🔥 2 - Ordenar por nome
    public static List<Produto> ordenarPorNome(List<Produto> produtos) {

        return produtos.stream()
                .sorted(Comparator.comparing(Produto::getNome))
                .collect(Collectors.toList());
    }

    // 🔥 3 - Buscar produto por nome usando Optional
    public static Optional<Produto> buscarProdutoPorNome(List<Produto> produtos, String nome) {

        return produtos.stream()
                .filter(p -> p.getNome().equalsIgnoreCase(nome))
                .findFirst();
    }
}