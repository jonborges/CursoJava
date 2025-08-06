package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.Category;
import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.LightNovel;
import academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.Promotion;

import java.util.*;
import java.util.function.BinaryOperator;
import java.util.function.Function;
import java.util.stream.Collectors;

import static academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.Promotion.NORMAL_PRICE;
import static academy.devdojo.maratonajava.javacore.ZZEstreams.dominio.Promotion.UNDER_PROMOTION;
import static java.util.stream.Collectors.groupingBy;

/*
  Este exemplo demonstra diferentes formas de agrupar e reduzir dados com Java Streams usando uma lista de LightNovels.

  O que faz:
  1. Agrupa os LightNovels por categoria e conta quantos livros existem em cada categoria.
  2. Agrupa por categoria e encontra o LightNovel mais caro em cada grupo, retornando um Optional<LightNovel>.
  3. Agrupa por categoria e retorna diretamente o LightNovel mais caro (sem Optional), usando collectingAndThen para extrair o valor.
  4. Cria um Map<Category, LightNovel> usando toMap, onde em caso de conflito mantém o LightNovel com maior preço.

  Quando usar:
  - Para análises e relatórios que envolvem agrupamento de dados.
  - Para encontrar elementos máximos/minimos dentro de grupos.
  - Para construir mapas personalizados resolvendo conflitos via uma função de mesclagem.

  Resultado:
  - Map<Category, Long>: contagem de livros por categoria.
  - Map<Category, Optional<LightNovel>>: livro mais caro (Optional) por categoria.
  - Map<Category, LightNovel>: livro mais caro por categoria, direto (sem Optional).
  - Map<Category, LightNovel>: mapa construído com lógica customizada para conflitos.
*/

public class StreamTest14 {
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
        Map<Category, Long> collect = lightNovels.stream().collect(groupingBy(LightNovel::getCategory, Collectors.counting()));
        System.out.println(collect);
        Map<Category, Optional<LightNovel>> collect1 = lightNovels.stream()
                .collect(groupingBy(LightNovel::getCategory, Collectors.maxBy(Comparator.comparing(LightNovel::getPrice))));
        System.out.println(collect1);

        Map<Category, LightNovel> collect2 = lightNovels.stream().collect(groupingBy(LightNovel::getCategory,
                Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparing(LightNovel::getPrice)), Optional::get)));
        System.out.println(collect2);

        Map<Category, LightNovel> collect3 = lightNovels.stream().collect(Collectors.toMap(LightNovel::getCategory, Function.identity(), BinaryOperator.maxBy(Comparator.comparing(LightNovel::getPrice))));
        System.out.println(collect3);
    }
}
