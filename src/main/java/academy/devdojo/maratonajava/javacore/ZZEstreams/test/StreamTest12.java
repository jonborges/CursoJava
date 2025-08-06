package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.Category;
import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.LightNovel;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

// Este exemplo demonstra duas abordagens para agrupar objetos em Java com base em uma propriedade (categoria):
//
// 1. Abordagem imperativa (tradicional):
//    - Utiliza laços (for) e estruturas condicionais (switch) para separar os objetos `LightNovel` em listas
//      específicas de acordo com sua `Category` (FANTASY, DRAMA, ROMANCE).
//    - Essas listas são então colocadas manualmente em um `Map<Category, List<LightNovel>>`.
//
// 2. Abordagem declarativa com Streams:
//    - Usa `Collectors.groupingBy()` para agrupar diretamente os objetos por categoria de forma mais concisa e funcional.
//
// Quando usar:
// - A abordagem com Streams é preferida quando se busca código mais limpo, legível e funcional.
// - A forma imperativa pode ser útil para iniciantes ou quando é necessário aplicar lógica adicional
//   durante a iteração.
//
// Ambas produzem o mesmo resultado: um `Map<Category, List<LightNovel>>` agrupando os light novels por categoria.


public class StreamTest12 {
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
        Map<Category, List<LightNovel>> categoryLightNovelMap = new HashMap<>();
        List<LightNovel> fantasy = new ArrayList<>();
        List<LightNovel> drama = new ArrayList<>();
        List<LightNovel> romance = new ArrayList<>();
        for (LightNovel lightNovel : lightNovels) {
            switch (lightNovel.getCategory()) {
                case DRAMA: drama.add(lightNovel); break;
                case FANTASY: fantasy.add(lightNovel); break;
                case ROMANCE: romance.add(lightNovel); break;
            }
        }
        categoryLightNovelMap.put(Category.DRAMA, drama);
        categoryLightNovelMap.put(Category.FANTASY, fantasy);
        categoryLightNovelMap.put(Category.ROMANCE, romance);
        System.out.println(categoryLightNovelMap);

        Map<Category, List<LightNovel>> collect = lightNovels.stream().collect(Collectors.groupingBy(LightNovel::getCategory));
        System.out.println(collect);
    }
}
