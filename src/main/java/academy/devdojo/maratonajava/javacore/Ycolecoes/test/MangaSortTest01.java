package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.dominio.Manga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;

/*
 * Demonstração de ordenação de objetos do tipo Manga em uma lista.
 *
 * O que acontece:
 * - Criamos uma lista de Mangas com alguns objetos.
 * - Primeiro, exibimos a lista na ordem de inserção.
 * - Usamos Collections.sort(mangas) para ordenar a lista com base na ordem natural definida na classe Manga,
 *   que deve implementar Comparable (por exemplo, ordenando por título ou outro critério definido).
 * - Depois exibimos a lista ordenada.
 * - Em seguida, usamos um Comparator externo (MangaByIdComparator) para ordenar a lista pela propriedade 'id' do Manga,
 *   sobrescrevendo a ordenação natural.
 * - A ordenação com Comparator é feita com mangas.sort(new MangaByIdComparator()).
 * - Por fim, imprimimos a lista ordenada pelo ID.
 *
 * Quando usar:
 * - Use Comparable (ordem natural) quando houver um critério padrão lógico para ordenar os objetos (ex: título, nome).
 * - Use Comparator quando quiser ordenar objetos por outros critérios (ex: por id, preço, data), especialmente se precisar de múltiplas formas de ordenar.
 * - Comparator é útil para ordenações pontuais, flexíveis e sem alterar a classe original.
 *
 * Importante:
 * - Para usar Collections.sort sem Comparator, a classe Manga deve implementar Comparable e seu método compareTo.
 * - Comparator é uma interface funcional, pode ser implementada via lambda para simplificar.
 */

class MangaByIdComparator implements Comparator<Manga> {

    @Override
    public int compare(Manga manga1, Manga manga2) {
        return manga1.getId().compareTo(manga2.getId());
    }
}

public class MangaSortTest01 {
    public static void main(String[] args) {
        List<Manga> mangas = new ArrayList<>(6);
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9));
        mangas.add(new Manga(1L, "Berserk", 9.5));
        mangas.add(new Manga(4L, "Pokemon", 3.2));
        mangas.add(new Manga(3L, "Attack on titan", 11.2));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99));

        for (Manga manga : mangas) {
            System.out.println(manga);
        }

        Collections.sort(mangas);
        System.out.println("-------------");
        for (Manga manga : mangas) {
            System.out.println(manga);
        }

//        Collections.sort(mangas, new MangaByIdComparator());
        mangas.sort(new MangaByIdComparator());
        System.out.println("-------------");
        for (Manga manga : mangas) {
            System.out.println(manga);
        }
    }
}
