package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.dominio.Manga;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Exemplo de ordenação de listas em Java usando Collections.sort()
 *
 * Objetivo:
 * Demonstrar como ordenar listas de objetos que implementam Comparable,
 * como String e Double, usando o método Collections.sort().
 *
 * O que acontece:
 * - Criamos listas de String e Double.
 * - Ordenamos as listas com Collections.sort(), que usa a ordenação natural dos elementos.
 * - Imprimimos as listas antes e depois da ordenação para mostrar a diferença.
 *
 * Quando usar:
 * - Sempre que precisar ordenar coleções de objetos que implementem Comparable.
 * - Para ordenar listas simples de tipos primitivos encapsulados ou Strings.
 *
 * Benefícios:
 * - Facilita a ordenação de dados para exibição, busca e outras operações.
 * - Utiliza implementação eficiente do algoritmo de ordenação interna do Java.
 */

public class ListSortTest01 {
    public static void main(String[] args) {
        List<String> mangas = new ArrayList<>(6);
        mangas.add("Hellsing Ultimate");
        mangas.add("Berserk");
        mangas.add("Pokemon");
        mangas.add("Attack on titan");
        mangas.add("Dragon ball Z");

        Collections.sort(mangas);

        List<Double> dinheiros = new ArrayList<>();
        dinheiros.add(100.21);
        dinheiros.add(23.98);
        dinheiros.add(21.21);
        dinheiros.add(98.10);


        for (String manga : mangas) {
            System.out.println(manga);
        }

        System.out.println(dinheiros);
        Collections.sort(dinheiros);
        System.out.println(dinheiros);

    }
}
