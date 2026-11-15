package model;

import java.util.Arrays;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class ExemplosStreams {
    void main() {
        System.out.println("--- 1. Remover elementos menores que 0 ---");
        List<Integer> numeros = Arrays.asList(-5, 10, 3, -2, 0, -8, 15);

        List<Integer> numerosPositivos = numeros.stream()
                .filter(n -> n >= 0)
                .collect(Collectors.toList());

        System.out.println("Original: " + numeros);
        System.out.println("Filtrado: " + numerosPositivos);


        System.out.println("\n--- 2. Exibir Strings que iniciam com 'P' (ou 'p') ---");
        List<String> palavras = Arrays.asList("Programação", "Java", "Python", "computador", "Português", "algoritmo");

        palavras.stream()
                .filter(p -> p != null && !p.isEmpty() && p.toLowerCase().startsWith("p"))
                .forEach(System.out::println);


        System.out.println("\n--- 3. Extrair palavras únicas de um parágrafo ---");
        String paragrafo = "Java é uma linguagem de programação poderosa. Programar em Java é divertido e Java é muito utilizado.";

        Set<String> palavrasUnicas = Arrays.stream(paragrafo.toLowerCase().split("\\P{L}+"))
                .filter(p -> !p.isEmpty())
                .collect(Collectors.toSet());

        System.out.println("Palavras únicas encontradas (" + palavrasUnicas.size() + "):");
        palavrasUnicas.forEach(System.out::println);
    }
}