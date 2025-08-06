package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Paths;
import java.util.Arrays;
import java.util.stream.IntStream;
import java.util.stream.Stream;


// Este trecho demonstra o uso de streams em Java para diferentes finalidades:
// - Gerar e filtrar números pares usando IntStream com rangeClosed e range.
// - Manipular e transformar strings com Stream.of() e map() para aplicar letras maiúsculas.
// - Calcular a média de um array de inteiros usando Arrays.stream().
// - Ler linhas de um arquivo texto e filtrar apenas as que contêm a palavra "Java" usando Files.lines().
// Esse exemplo é útil para praticar operações com a API de Streams, incluindo leitura de arquivos,
// transformações, filtragem e estatísticas simples.


public class StreamTest09 {
    public static void main(String[] args) {
        IntStream.rangeClosed(1, 50).filter(n -> n % 2 == 0).forEach(n -> System.out.print(n + " "));
        System.out.println();
        IntStream.range(1, 50).filter(n -> n % 2 == 0).forEach(n -> System.out.print(n + " "));
        System.out.println();

        Stream.of("Eleve ", "O ", "Cosmo ", "no seu coração")
                .map(String::toUpperCase)
                .forEach(s -> System.out.print(s + " "));
        System.out.println();

        int[] num = {1, 2, 3, 4, 5};
        Arrays.stream(num)
                .average()
                .ifPresent(System.out::println);

        try (Stream<String> lines = Files.lines(Paths.get("file.txt"))) {

            lines.filter(s -> s.contains("Java")).forEach(System.out::println);

        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
