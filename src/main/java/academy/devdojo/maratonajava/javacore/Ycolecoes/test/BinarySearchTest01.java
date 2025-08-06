package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

/*
 * Exemplo: Busca Binária com Collections.binarySearch
 *
 * Objetivo:
 * Demonstrar como usar o método binarySearch para localizar elementos em uma lista ordenada.
 *
 * O que está sendo feito:
 * - Cria-se uma lista de inteiros e adiciona elementos desordenados.
 * - A lista é ordenada com Collections.sort.
 * - Usa-se Collections.binarySearch para buscar valores na lista.
 * - O método retorna:
 *    - O índice do elemento se ele for encontrado.
 *    - Caso contrário, um valor negativo calculado como (-(ponto de inserção) - 1),
 *      indicando a posição onde o elemento poderia ser inserido para manter a ordem.
 *
 * Observações:
 * - Para usar binarySearch corretamente, a lista deve estar ordenada.
 * - Entender o valor negativo retornado é importante para manipular inserções e buscas eficientes.
 *
 * Exemplo no código:
 * - Busca pelo valor 0 retorna o índice correto (0).
 * - Busca pelo valor -1, que não existe, retorna um valor negativo indicando onde -1 seria inserido.
 */

public class BinarySearchTest01 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(2);
        numbers.add(0);
        numbers.add(4);
        numbers.add(3);
        // (-(ponto de inserção) -1)
        // index 0,1,2,3
        // value 1,2,3,4
        Collections.sort(numbers);
        System.out.println(Collections.binarySearch(numbers, 0));
        System.out.println(Collections.binarySearch(numbers, -1));


    }
}
