package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.LightNovel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;
import java.util.stream.Collectors;

/*
 * Streams (API Stream) — O que é e quando usar
 *
 * O que é:
 * API Stream é uma forma funcional e declarativa de processar coleções em Java.
 * Permite ordenar, filtrar, transformar e coletar dados de maneira concisa e legível.
 * As operações são encadeadas, podendo ser paralelizadas e otimizadas internamente.
 *
 * Quando usar:
 * - Para manipulação e processamento de coleções de forma clara e concisa
 * - Quando quiser evitar código imperativo (loops explícitos e condicionais)
 * - Para facilitar a leitura e manutenção do código
 * - Em operações que envolvem filtros, ordenações, transformações e agregações
 */

public class StreamTest02 {
    private static List<LightNovel> lightNovels = new ArrayList<>(List.of(
            new LightNovel("Tensei Shittara", 8.99),
            new LightNovel("Overlord", 3.99),
            new LightNovel("Violet Evergarden", 5.99),
            new LightNovel("No Game no life", 2.99),
            new LightNovel("Fullmetal Alchemist", 5.99),
            new LightNovel("Kumo desuga", 1.99),
            new LightNovel("Monogatari", 4.00)
    ));

    public static void main(String[] args) {
        List<String> titles = lightNovels.stream()
                .sorted(Comparator.comparing(LightNovel::getTitle))
                .filter(ln -> ln.getPrice() <= 4)
                .limit(3)
                .map(LightNovel::getTitle)
                .collect(Collectors.toList());

        System.out.println(titles);
    }
}
