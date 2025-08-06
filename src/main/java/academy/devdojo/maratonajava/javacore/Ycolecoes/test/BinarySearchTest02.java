package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.dominio.Manga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Exemplo: Busca Binária em Lista de Objetos com Comparator
 *
 * Objetivo:
 * Demonstrar como usar Collections.binarySearch para buscar objetos complexos em uma lista
 * ordenada usando um Comparator personalizado.
 *
 * O que está sendo feito:
 * - Cria-se uma lista de objetos Manga com atributos id, nome e preço.
 * - Um Comparator (MangaByIdComparator) é usado para ordenar a lista pelo id do manga.
 * - A lista é ordenada com mangas.sort(comparator).
 * - Cria-se um objeto Manga para buscar na lista usando binarySearch, passando o mesmo Comparator.
 * - O método retorna o índice do objeto se encontrado ou um valor negativo indicando onde
 *   ele poderia ser inserido.
 *
 * Quando usar:
 * - Para buscar objetos não primitivos em listas ordenadas por critérios específicos.
 * - Quando a ordenação natural (Comparable) não é suficiente ou não existe.
 * - Para realizar buscas eficientes em listas ordenadas usando regras customizadas.
 *
 * Observações:
 * - É importante garantir que a lista esteja ordenada segundo o mesmo Comparator usado na busca.
 * - O resultado da busca pode ser usado para inserções mantendo a ordem.
 */

public class BinarySearchTest02 {
    public static void main(String[] args) {
        MangaByIdComparator mangaByIdComparator = new MangaByIdComparator();

        List<Manga> mangas = new ArrayList<>(6);
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9));
        mangas.add(new Manga(1L, "Berserk", 9.5));
        mangas.add(new Manga(4L, "Pokemon", 3.2));
        mangas.add(new Manga(3L, "Attack on titan", 11.2));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99));

//        Collections.sort(mangas);
        mangas.sort(mangaByIdComparator);
        for (Manga manga : mangas) {
            System.out.println(manga);
        }

        Manga mangaToSearch = new Manga(6L, "Dragon ball Z", 2.99);

        System.out.println(Collections.binarySearch(mangas, mangaToSearch, mangaByIdComparator));

    }
}
