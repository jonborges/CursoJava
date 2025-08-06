package academy.devdojo.maratonajava.javacore.ZZClambdas.test;

import java.util.List;
import java.util.function.Consumer;

public class LambdaTest01 {
    public static void main(String[] args) {
        List<String> strings = List.of("William", "Suane", "Luffy", "Zoro");
        List<Integer> integers = List.of(1, 2, 3, 4, 5);

        // Para que serve: aplicar uma operação em cada elemento da lista usando expressão lambda
        // Quando usar: ao iterar coleções de forma funcional, sem usar "loops" explícitos
        // Observação: forma tradicional com lambda; pode ser substituída por method reference (::)
        forEach(strings, s -> System.out.println(s));
        forEach(integers, i -> System.out.println(i));
    }

    // Método genérico que aplica uma operação (Consumer) a cada elemento da lista
    private static <T> void forEach(List<T> list, Consumer<T> consumer) {
        for (T e : list) {
            consumer.accept(e);
        }
    }
}
