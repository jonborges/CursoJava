package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.LightNovel;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.List;

/*
 * Stream Match & Find
 *
 * O que é:
 * - anyMatch: verifica se **qualquer** elemento do stream satisfaz a condição.
 * - allMatch: verifica se **todos** os elementos satisfazem a condição.
 * - noneMatch: verifica se **nenhum** elemento satisfaz a condição.
 * - findAny: retorna **qualquer** elemento que satisfaça a condição (pode ser usado em streams paralelos).
 * - findFirst: retorna o **primeiro** elemento que satisfaça a condição.
 *
 * Quando usar:
 * - Use anyMatch/allMatch/noneMatch para checar condições booleanas em coleções de forma rápida.
 * - Use findAny/findFirst para buscar elementos com base em um filtro, opcionalmente ordenado.
 *
 * Observação:
 * - findFirst é determinístico (sempre o primeiro), findAny pode retornar qualquer um (mais rápido em paralelo).
 */

public class StreamTest06 {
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
        System.out.println(lightNovels.stream().anyMatch(ln -> ln.getPrice() > 0));
        System.out.println(lightNovels.stream().allMatch(ln -> ln.getPrice() > 0));
        System.out.println(lightNovels.stream().noneMatch(ln -> ln.getPrice() < 0));
        lightNovels.stream()
                .filter(ln -> ln.getPrice() > 3)
                .findAny()
                .ifPresent(System.out::println);

        lightNovels.stream()
                .filter(ln -> ln.getPrice() > 3)
                .sorted(Comparator.comparing(LightNovel::getPrice).reversed())
                .findFirst()
                .ifPresent(System.out::println);

        lightNovels.stream()
                .filter(ln -> ln.getPrice() > 3)
                .max(Comparator.comparing(LightNovel::getPrice))
                .ifPresent(System.out::println);
    }
}
