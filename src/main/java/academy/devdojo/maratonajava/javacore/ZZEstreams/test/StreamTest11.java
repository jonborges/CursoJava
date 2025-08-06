package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.LightNovel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.stream.Collectors;
// Este exemplo demonstra o uso de operações de redução e coleta com a API de Streams em Java,
// aplicadas a uma lista de objetos do tipo LightNovel.
//
// Funcionalidades demonstradas:
// - Contagem de elementos com `count()` e `Collectors.counting()`.
// - Obtenção do item mais caro com `max()` e `Collectors.maxBy()` usando Comparator.
// - Soma total dos preços com `mapToDouble().sum()` e `Collectors.summingDouble()`.
// - Cálculo da média dos preços com `average()` e `Collectors.averagingDouble()`.
// - Coleta de estatísticas descritivas com `Collectors.summarizingDouble()` (como count, sum, min, max, average).
// - Criação de uma String com todos os títulos, separados por vírgula, usando `Collectors.joining()`.
//
// Quando usar:
// Utilize este tipo de abordagem com Streams quando for necessário realizar operações estatísticas,
// agregações ou extrair informações resumidas de uma coleção de objetos de forma concisa e funcional.


public class StreamTest11 {
    private static List<LightNovel> lightNovels = new ArrayList<>(List.of(
            new LightNovel("Tensei Shittara", 8.99),
            new LightNovel("Overlord", 10.99),
            new LightNovel("Violet Evergarden", 5.99),
            new LightNovel("No Game no life", 2.99),
            new LightNovel("Fullmetal Alchemist", 5.99),
            new LightNovel("Kumo desuga", 1.99),
            new LightNovel("Kumo desuga", 1.99),
            new LightNovel("Monogatari", 4.00)
    ));

    public static void main(String[] args) {
        System.out.println(lightNovels.stream().count());
        System.out.println(lightNovels.stream().collect(Collectors.counting()));

        lightNovels.stream().max(Comparator.comparing(LightNovel::getPrice)).ifPresent(System.out::println);
        lightNovels.stream().collect(Collectors.maxBy(Comparator.comparing(LightNovel::getPrice))).ifPresent(System.out::println);

        System.out.println(lightNovels.stream().mapToDouble(LightNovel::getPrice).sum());
        System.out.println(lightNovels.stream().collect(Collectors.summingDouble(LightNovel::getPrice)));

        lightNovels.stream().mapToDouble(LightNovel::getPrice).average().ifPresent(System.out::println);
        System.out.println(lightNovels.stream().collect(Collectors.averagingDouble(LightNovel::getPrice)));

        DoubleSummaryStatistics collect = lightNovels.stream().collect(Collectors.summarizingDouble(LightNovel::getPrice));
        System.out.println(collect);

        String titles = lightNovels.stream().map(LightNovel::getTitle).collect(Collectors.joining(", "));
        System.out.println(titles);
    }
}
