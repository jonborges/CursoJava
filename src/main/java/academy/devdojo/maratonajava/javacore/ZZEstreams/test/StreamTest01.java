package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.LightNovel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
 * Streams (antes de usar Streams) — O que é e quando usar
 *
 * O que é:
 * Neste exemplo, fazemos uma ordenação e filtragem "manual" de uma lista,
 * usando um "loop" for tradicional, ordenando com Comparator e adicionando
 * os elementos que satisfazem a condição em outra lista.
 * Isso é o jeito clássico de processar coleções antes da introdução das Streams.
 *
 * Quando usar:
 * - Quando precisar de controle explícito sobre o loop e o fluxo de execução
 * - Para tarefas simples onde o uso de Streams possa ser considerado excessivo
 * - Em versões antigas do Java (antes do Java 8)
 *
 * Para operações mais declarativas e menos verbosas, considere usar Streams.
 */

//1. Order LightNovel by title
//2. Retrieve the first 3 light novels with price less than 4
public class StreamTest01 {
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
        lightNovels.sort(Comparator.comparing(LightNovel::getTitle));
        List<String> titles = new ArrayList<>();
        for (LightNovel lightNovel : lightNovels) {
            if (lightNovel.getPrice() <= 4) {
                titles.add(lightNovel.getTitle());
            }
            if (titles.size() >= 3) {
                break;
            }
        }

        System.out.println(lightNovels);
        System.out.println(titles);
    }
}
