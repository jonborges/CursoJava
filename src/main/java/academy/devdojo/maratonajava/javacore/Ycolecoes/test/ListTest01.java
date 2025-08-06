package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import java.util.ArrayList;
import java.util.List;

/*
 * Demonstração básica do uso da interface List e da classe ArrayList em Java.
 *
 * O que acontece:
 * - Criamos duas listas de strings com capacidade inicial de 16 elementos.
 * - Adicionamos elementos individualmente em cada lista.
 * - Usamos addAll para adicionar todos os elementos da segunda lista na primeira.
 * - Percorremos a lista resultante com um loop for-each e com um loop tradicional com índice,
 *   exibindo os elementos.
 *
 * Quando usar:
 * - Quando precisar armazenar uma coleção ordenada de elementos que pode crescer dinamicamente.
 * - Quando precisar combinar várias listas ou adicionar vários elementos de uma só vez.
 * - Quando quiser iterar facilmente pelos elementos usando loops for-each ou por índice.
 *
 * Benefícios:
 * - ArrayList oferece acesso rápido por índice e facilidade de manipulação.
 * - Suporta métodos úteis como addAll para operações em coleções.
 */

public class ListTest01 {
    public static void main(String[] args) {
        List<String> names = new ArrayList<>(16);
        List<String> names2 = new ArrayList<>(16);
        names.add("William");
        names.add("DevDojo");
        names2.add("Suane");
        names2.add("Academy");

//        System.out.println(names.remove("william"));
        names.addAll(names2);

        for (String name : names) {
            System.out.println(name);
        }

        System.out.println("----------");
        for (int i = 0; i < names.size(); i++) {
            System.out.println(names.get(i));
        }
    }
}
