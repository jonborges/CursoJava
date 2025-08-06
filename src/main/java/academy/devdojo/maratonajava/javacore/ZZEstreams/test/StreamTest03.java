package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.LightNovel;

import java.util.ArrayList;
import java.util.List;
import java.util.stream.Stream;

/*
 * Streams - Operações Distinct e Count
 *
 * O que é:
 * - distinct() remove elementos duplicados da stream, baseado no método equals/hashCode do objeto.
 * - count() retorna a quantidade de elementos na stream após as operações aplicadas.
 *
 * Quando usar:
 * - distinct() quando quiser garantir que não haja elementos repetidos em uma coleção ou processamento.
 * - count() para obter a quantidade de elementos que atendem a um filtro ou condição.
 *
 * Exemplo:
 * Contar quantos LightNovels têm preço menor ou igual a 4, sem considerar duplicatas.
 */

public class StreamTest03 {
    private static List<LightNovel> lightNovels = new ArrayList<>(List.of(
            new LightNovel("Tensei Shittara", 8.99),
            new LightNovel("Overlord", 3.99),
            new LightNovel("Violet Evergarden", 5.99),
            new LightNovel("No Game no life", 2.99),
            new LightNovel("Fullmetal Alchemist", 5.99),
            new LightNovel("Kumo desuga", 1.99),
            new LightNovel("Kumo desuga", 1.99),
            new LightNovel("Monogatari", 4.00)
    ));

    public static void main(String[] args) {
        Stream<LightNovel> stream = lightNovels.stream();
        lightNovels.forEach(System.out::println);
        long count = stream
                .distinct()
                .filter(ln -> ln.getPrice() <= 4)
                .count();

        System.out.println(count);
    }
}
