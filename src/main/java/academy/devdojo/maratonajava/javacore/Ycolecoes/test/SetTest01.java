package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.dominio.Manga;

import java.util.HashSet;
import java.util.LinkedHashSet;
import java.util.Set;

// Set é uma coleção que não permite elementos duplicados.
// LinkedHashSet mantém a ordem de inserção dos elementos.
// HashSet não mantém ordem, mas tem melhor performance para operações básicas.

// Dicas sobre Set e LinkedHashSet:
// 1. Use Set quando quiser garantir que não existam elementos duplicados.
// 2. Use LinkedHashSet quando quiser manter a ordem de inserção dos elementos.
// 3. Para melhorar a performance, prefira HashSet quando a ordem não importar.
// 4. É importante que os objetos armazenados implementem corretamente hashCode() e equals() para evitar duplicatas.
// 5. No exemplo, a duplicata "Dragon ball Z" não será adicionada novamente ao conjunto.

public class SetTest01 {
    public static void main(String[] args) {
        Set<Manga> mangas = new LinkedHashSet<>();
        mangas.add(new Manga(5L, "Hellsing Ultimate", 19.9, 0));
        mangas.add(new Manga(1L, "Berserk", 9.5, 5));
        mangas.add(new Manga(4L, "Pokemon", 3.2, 0));
        mangas.add(new Manga(3L, "Attack on titan", 11.2, 2));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99, 0));
        mangas.add(new Manga(2L, "Dragon ball Z", 2.99, 0));

        for (Manga manga : mangas) {
            System.out.println(manga);
        }

    }
}
