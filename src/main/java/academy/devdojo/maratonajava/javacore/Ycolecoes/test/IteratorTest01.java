package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.dominio.Manga;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;

/*
 * Exemplo de uso de Iterator e remoção segura de elementos em coleções
 *
 * Objetivo:
 * Demonstrar como remover elementos de uma coleção (List) enquanto itera sobre ela,
 * sem causar erros de concorrência (ConcurrentModificationException).
 *
 * O que acontece:
 * - Cria-se uma lista ligada (LinkedList) com objetos Manga.
 * - Alguns Mangas têm quantidade igual a zero.
 * - Usa-se o método removeIf para remover todos os Mangas cuja quantidade seja zero.
 *
 * Alternativa comentada:
 * - Um Iterator explícito também pode ser usado para iterar e remover elementos com segurança.
 *
 * Quando usar:
 * - Quando precisar filtrar ou remover elementos de uma coleção durante a iteração.
 * - Para evitar erros comuns ao modificar coleções diretamente dentro de loops.
 *
 * Benefícios:
 * - Código mais limpo e seguro.
 * - Evita exceções e problemas de concorrência na manipulação de coleções.
 */

public class IteratorTest01 {
    public static void main(String[] args) {
        List<Manga> mangas = new LinkedList<>();
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9, 0));
        mangas.add(new Manga(1L, "Berserk", 9.5, 5));
        mangas.add(new Manga(4L, "Pokemon", 3.2, 0));
        mangas.add(new Manga(3L, "Attack on titan", 11.2, 2));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99, 0));

//        Iterator<Manga> mangaIterator = mangas.iterator();
//        while(mangas.iterator().hasNext()) {
//            if(mangaIterator.next().getQuantity() == 0) {
//                mangaIterator.remove();
//            }
//        }

        mangas.removeIf(manga -> manga.getQuantity() == 0);

        System.out.println(mangas);
    }
}
