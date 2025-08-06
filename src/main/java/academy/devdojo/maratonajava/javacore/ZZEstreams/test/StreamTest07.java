package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import java.util.List;

/*
 * Stream Reduce
 *
 * O que é:
 * - reduce é uma operação terminal que reduz os elementos de um stream a um único valor,
 *   aplicando uma função acumuladora (como soma, multiplicação, máximo, etc).
 * - Pode receber um valor inicial (identidade) e uma função que combina dois elementos.
 *
 * Quando usar:
 * - Use reduce para agregar elementos de uma coleção em um único resultado, como somar números,
 *   multiplicar, encontrar máximo/mínimo, concatenar strings, etc.
 *
 * Observações:
 * - Quando usado sem valor inicial, retorna Optional<T> (pode não ter resultado).
 * - Com valor inicial, retorna diretamente o valor acumulado.
 * - É fundamental que a função acumuladora seja associativa para garantir resultados corretos.
 */

public class StreamTest07 {
    public static void main(String[] args) {
        List<Integer> integers = List.of(1, 2, 3, 4, 5, 6);

        integers.stream().reduce((x, y) -> x + y).ifPresent(System.out::println);
        System.out.println(integers.stream().reduce(0, (x, y) -> x + y));

        integers.stream().reduce(Integer::sum).ifPresent(System.out::println);
        System.out.println(integers.stream().reduce(0, Integer::sum));

        System.out.println("-------------------");

        integers.stream().reduce((x, y) -> x * y).ifPresent(System.out::println);
        System.out.println(integers.stream().reduce(1, (x, y) -> x * y));

        System.out.println("-------------------");

        integers.stream().reduce((x, y) -> x > y ? x : y).ifPresent(System.out::println);
        System.out.println(integers.stream().reduce(0, Integer::max));
    }
}
