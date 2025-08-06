package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import java.util.stream.LongStream;
import java.util.stream.Stream;

/*
  Este exemplo compara diferentes formas de somar números de 1 até um limite usando Java Streams e loops tradicionais.

  O que faz:
  - Mostra o número de núcleos da CPU disponíveis.
  - Executa a soma usando um loop for tradicional.
  - Executa a soma usando Stream.iterate sequencial.
  - Executa a soma usando Stream.iterate em paralelo.
  - Executa a soma usando LongStream.rangeClosed sequencial.
  - Executa a soma usando LongStream.rangeClosed em paralelo.

  Objetivo:
  - Demonstrar diferenças de desempenho entre loops, streams sequenciais e streams paralelos.
  - Mostrar que streams paralelos e LongStream podem otimizar operações em grandes volumes de dados.
  - Evidenciar que o uso de Stream.iterate em paralelo pode ser ineficiente por não ser facilmente paralelizável.

  Resultados esperados:
  - Loop for geralmente mais rápido que Stream.iterate sequencial.
  - Stream.iterate paralelo pode ser lento ou ineficiente.
  - LongStream.rangeClosed paralelo costuma ser a abordagem mais performática para este problema.
*/


public class StreamTest16 {
    public static void main(String[] args) {
        System.out.println(Runtime.getRuntime().availableProcessors());
        long num = 10_000_000;
        sumFor(num);
        sumStreamIterate(num);
        sumParallelStreamIterate(num);
        sumLongStreamIterate(num);
        sumParallelLongStreamIterate(num);
    }

    private static void sumFor(long num) {
        System.out.println("Sum for");
        long result = 0;
        long init = System.currentTimeMillis();
        for (long i = 0; i <= num; i++) {
            result += i;
        }
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end - init) + "ms");
    }

    private static void sumStreamIterate(long num) {
        System.out.println("Sum sumStreamIterate");
        long init = System.currentTimeMillis();
        long result = Stream.iterate(1L, i -> i + 1).limit(num).reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end - init) + "ms");
    }
    //[1,2,3,4,5,6,7,8,9,0]
    // 1 - 1-5
    // 2 - 6-0
    private static void sumParallelStreamIterate(long num) {
        System.out.println("Sum sumParallelStreamIterate");
        long init = System.currentTimeMillis();
        long result = Stream.iterate(1L, i -> i + 1).limit(num).parallel().reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end - init) + "ms");
    }

    private static void sumLongStreamIterate(long num) {
        System.out.println("Sum sumLongStreamIterate");
        long init = System.currentTimeMillis();
        long result = LongStream.rangeClosed(1L,num).reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end - init) + "ms");
    }

    private static void sumParallelLongStreamIterate(long num) {
        System.out.println("Sum sumParallelLongStreamIterate");
        long init = System.currentTimeMillis();
        long result = LongStream.rangeClosed(1L,num).parallel().reduce(0L, Long::sum);
        long end = System.currentTimeMillis();
        System.out.println(result + " " + (end - init) + "ms");
    }
}
