package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.Category;
import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.LightNovel;
import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.Promotion;


import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

import static academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.Promotion.*;
import static java.util.stream.Collectors.groupingBy;

// Este exemplo mostra como agrupar elementos usando múltiplos critérios com Java Streams.
//
// O que faz:
// 1. Agrupa os objetos `LightNovel` com base na enum `Promotion`:
//    - `UNDER_PROMOTION`: preço abaixo de 6
//    - `NORMAL_PRICE`: preço igual ou acima de 6
//
// 2. Também demonstra agrupamento **aninhado**:
//    - Agrupa primeiro por `Category` (FANTASY, DRAMA, etc.)
//    - Dentro de cada categoria, agrupa por `Promotion`
//
// Quando usar:
// - Use este padrão quando precisar organizar dados complexos em estruturas de agrupamento por múltiplos critérios.
// - É útil para gerar relatórios, dashboards, ou categorizar dados em camadas (ex: Categoria → Promoção → Produtos).
//
// Resultado:
// - Primeiro `Map<Promotion, List<LightNovel>>`: simples agrupamento por promoção.
// - Segundo `Map<Category, Map<Promotion, List<LightNovel>>>`: agrupamento por categoria e, dentro dela, por promoção.


public class StreamTest13 {
    private static List<LightNovel> lightNovels = new ArrayList<>(List.of(
            new LightNovel("Tensei Shittara", 8.99, Category.FANTASY),
            new LightNovel("Overlord", 10.99, Category.FANTASY),
            new LightNovel("Violet Evergarden", 5.99, Category.DRAMA),
            new LightNovel("No Game no life", 2.99, Category.FANTASY),
            new LightNovel("Fullmetal Alchemist", 5.99, Category.FANTASY),
            new LightNovel("Kumo desuga", 1.99, Category.FANTASY),
            new LightNovel("Kumo desuga", 1.99, Category.FANTASY),
            new LightNovel("Monogatari", 4.00, Category.ROMANCE)
    ));

    public static void main(String[] args) {
        Map<Promotion, List<LightNovel>> collect = lightNovels
                .stream()
                .collect(groupingBy(StreamTest13::getPromotion
                ));
        System.out.println(collect);
        // Map<Category, Map<Promotion, List<LightNovel>>>

        Map<Category, Map<Promotion, List<LightNovel>>> collect1 = lightNovels
                .stream()
                .collect(groupingBy(LightNovel::getCategory,
                        groupingBy(StreamTest13::getPromotion)));
        System.out.println(collect1);
    }

    private static Promotion getPromotion(LightNovel ln) {
        return ln.getPrice() < 6 ? UNDER_PROMOTION : NORMAL_PRICE;
    }
}
