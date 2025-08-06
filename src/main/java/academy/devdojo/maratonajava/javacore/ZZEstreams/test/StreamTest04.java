package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;

/*
 * Streams - flatMap
 *
 * O que é:
 * - flatMap "achata" uma estrutura de dados aninhada (ex: List<List<T>>) transformando em um único stream contínuo.
 *
 * Quando usar:
 * - Quando você tem coleções aninhadas (listas dentro de listas) e quer processar todos os elementos em sequência,
 *   sem precisar fazer loops aninhados.
 *
 * Exemplo:
 * Dada uma lista de listas de nomes, flatMap permite iterar por todos os nomes diretamente como se fosse uma única lista.
 */

public class StreamTest04 {
    public static void main(String[] args) {
        List<List<String>> devdojo = new ArrayList<>();
        List<String> graphicDesigners = List.of("Wildnei Suane", "Catarina Santos", "Sandy Carolina");
        List<String> developers = List.of("William", "David", "Harisson");
        List<String> students = List.of("Édipo", "Gustavo Lima", "Gustavo Mendes", "Guilherme");
        devdojo.add(graphicDesigners);
        devdojo.add(developers);
        devdojo.add(students);

        for (List<String> people : devdojo) {
            for (String person : people) {
                System.out.println(person);
            }
        }
        System.out.println("----");
        devdojo.stream().flatMap(Collection::stream).forEach(System.out::println);
    }
}
