package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import java.util.Arrays;
import java.util.concurrent.ThreadLocalRandom;
import java.util.stream.Stream;

// Este código demonstra diferentes formas de gerar streams infinitas em Java:
// - Stream.iterate(1, n -> n + 2): gera uma sequência de números ímpares a partir de 1.
// - Stream.iterate(new int[]{0, 1}, ...): gera os pares da sequência de Fibonacci como arrays,
//   mostrando tanto os pares quanto apenas os primeiros valores da sequência.
// - Stream.generate(() -> random.nextInt(1, 10000)): gera números aleatórios entre 1 e 9999.
//
// Essas abordagens são úteis quando se quer trabalhar com streams infinitas que precisam ser limitadas
// por alguma condição (como `.limit(n)`) e são bastante utilizadas em algoritmos geradores,
// simulações e testes.

public class StreamTest10 {
    public static void main(String[] args) {
        Stream.iterate(1, n -> n + 2)
                .limit(10)
                .forEach(System.out::println);
        // 0,1,1,2,3,5,8,13,21,34
        //  0 1
        // (0,1) (1,1) (1,2) (2,3) (3,5) (5,8)
        Stream.iterate(new int[]{0, 1}, n -> new int[]{n[1], n[0] + n[1]})
                .limit(10)
                .forEach(a -> System.out.println(Arrays.toString(a)));

        Stream.iterate(new int[]{0, 1}, n -> new int[]{n[1], n[0] + n[1]})
                .limit(10)
                .map(a -> a[0])
                .forEach(System.out::println);

        ThreadLocalRandom random = ThreadLocalRandom.current();
        Stream.generate(() -> random.nextInt(1, 10000))
                .limit(90)
                .forEach(System.out::println);
    }
}
