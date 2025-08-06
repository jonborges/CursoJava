package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import java.util.Map;
import java.util.NavigableMap;
import java.util.TreeMap;

/*
 * Exemplo de uso do NavigableMap com TreeMap.
 *
 * O TreeMap é uma implementação de Map que mantém as chaves ordenadas naturalmente (aqui, strings em ordem alfabética).
 * NavigableMap adiciona métodos para navegação e busca de chaves próximas a uma dada chave.
 *
 * Entradas adicionadas:
 * - "A" -> "Letra A"
 * - "D" -> "Letra D"
 * - "B" -> "Letra B"
 * - "C" -> "Letra C"
 * - "E" -> "Letra E"
 *
 * Como o TreeMap mantém a ordem natural das chaves, a impressão das entradas será ordenada:
 * A - Letra A
 * B - Letra B
 * C - Letra C
 * D - Letra D
 * E - Letra E
 *
 * Métodos usados:
 * - headMap("C", true): retorna o submap com todas as chaves menores ou iguais a "C" (inclusive "C").
 * - ceilingKey("C"): retorna a menor chave maior ou igual a "C" (aqui é "C" mesmo).
 * - higherKey("C"): retorna a menor chave estritamente maior que "C" (aqui é "D").
 * - lowerKey("C"): retorna a maior chave estritamente menor que "C" (aqui é "B").
 * - floorKey("C"): retorna a maior chave menor ou igual a "C" (aqui é "C").
 *
 * Isso permite navegar eficientemente dentro do mapa ordenado para encontrar posições relativas às chaves.
 */

public class NavigableMapTest01 {
    public static void main(String[] args) {
        NavigableMap<String, String> map = new TreeMap<>();
        map.put("A", "Letra A");
        map.put("D", "Letra D");
        map.put("B", "Letra B");
        map.put("C", "Letra C");
        map.put("E", "Letra E");

        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + "-" + entry.getValue());
        }
        // lower <
        // floor <=
        // higher >
        // ceiling >=
        System.out.println(map.headMap("C", true));
        System.out.println(map.ceilingKey("C"));
        System.out.println(map.higherKey("C"));
        System.out.println(map.lowerKey("C"));
        System.out.println(map.floorKey("C"));
    }
}
