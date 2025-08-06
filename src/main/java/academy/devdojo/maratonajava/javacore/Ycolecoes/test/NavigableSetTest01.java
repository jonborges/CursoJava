package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.dominio.Manga;
import academy.devdojo.maratonajava.javacore.Ycolecoes.dominio.Smartphone;

import java.util.Comparator;
import java.util.NavigableSet;
import java.util.TreeSet;

// Quando usar NavigableSet:
// Use NavigableSet quando precisar de um conjunto ordenado que permita operações de navegação
// eficientes, como buscar o maior elemento menor que um dado (lower), ou o menor maior (higher),
// além de poder obter subconjuntos ordenados.

// Dicas sobre NavigableSet:
// 1. NavigableSet é uma subinterface de SortedSet, que além de manter os elementos ordenados,
//    oferece métodos para navegação baseados na ordem.
// 2. TreeSet é a implementação mais comum de NavigableSet.
// 3. É muito útil em algoritmos que precisam encontrar elementos "próximos" em uma ordem natural ou personalizada.
// 4. Métodos como lower(), floor(), higher() e ceiling() ajudam a implementar buscas de intervalos e limites.
// 5. pollFirst() e pollLast() removem e retornam o menor e maior elemento, respectivamente, útil para filas ou pilhas ordenadas.
// 6. Duplicatas são evitadas baseando-se no Comparator ou na ordem natural dos elementos.
// 7. É importante que o Comparator usado seja consistente com equals para evitar comportamento inesperado.

class SmartphoneMarcaComparator implements Comparator<Smartphone> {

    @Override
    public int compare(Smartphone o1, Smartphone o2) {
        return o1.getMarca().compareTo(o2.getMarca());
    }
}

class MangaPrecoComparator implements Comparator<Manga> {

    @Override
    public int compare(Manga o1, Manga o2) {
        return Double.compare(o1.getPrice(), o2.getPrice());
    }
}

public class NavigableSetTest01 {
    public static void main(String[] args) {
        NavigableSet<Smartphone> set = new TreeSet<>(new SmartphoneMarcaComparator());
        Smartphone smartphone = new Smartphone("123", "Nokia");
        set.add(smartphone);
        NavigableSet<Manga> mangas = new TreeSet<>(new MangaPrecoComparator());
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9, 0));
        mangas.add(new Manga(1L, "Berserk", 9.5, 5));
        mangas.add(new Manga(4L, "Pokemon", 3.2, 0));
        mangas.add(new Manga(3L, "Attack on titan", 11.2, 2));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99, 0));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99, 0));
        mangas.add(new Manga(2L, "Aaragon", 2.99, 0));
        for (Manga manga : mangas) {
            System.out.println(manga);
        }

        Manga yuyu = new Manga(21L, "Yu yu Hakusho", 3.2, 5);

        // lower <
        // floor <=
        // higher >
        // ceiling >=
        System.out.println("---------------");
        System.out.println(mangas.lower(yuyu));
        System.out.println(mangas.floor(yuyu));
        System.out.println(mangas.higher(yuyu));
        System.out.println(mangas.ceiling(yuyu));

        System.out.println(mangas.size());
        System.out.println(mangas.pollLast());
        System.out.println(mangas.size());
    }
}
