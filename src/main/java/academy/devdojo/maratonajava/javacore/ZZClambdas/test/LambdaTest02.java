package academy.devdojo.maratonajava.javacore.ZZClambdas.test;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;

public class LambdaTest02 {
    public static void main(String[] args) {
        List<String> strings = List.of("Natsu", "Allucard");

        // Para que serve: aplica uma transformação nos elementos da lista (ex: obter o tamanho das strings)
        // Quando usar: quando for necessário mapear uma lista de um tipo para outro
        List<Integer> integers = map(strings, (String s) -> s.length());

        // Outra transformação: converte todas as "strings" para letras maiúsculas
        List<String> map = map(strings, s -> s.toUpperCase());

        System.out.println(integers);
        System.out.println(map);
    }

    // Método genérico que aplica uma função (Function<T, R>) a cada elemento de uma lista
    // e retorna uma nova lista com os resultados da transformação
    private static <T, R> List<R> map(List<T> list, Function<T, R> function) {
        List<R> result = new ArrayList<>();
        for (T e : list) {
            R r = function.apply(e);
            result.add(r);
        }
        return result;
    }
}
