package academy.devdojo.maratonajava.javacore.ZZEstreams.test;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;
import java.util.stream.Stream;

/*
 * Streams - map vs flatMap
 *
 * O que é:
 * - map transforma cada elemento do stream em outro elemento (pode ser qualquer objeto).
 * - flatMap transforma cada elemento em um stream e "achata" (flatten) os streams resultantes em um único stream contínuo.
 *
 * Quando usar:
 * - Use map quando cada elemento vira um elemento único.
 * - Use flatMap quando cada elemento vira múltiplos elementos (ex: array, lista) e você quer um stream plano.
 *
 * Exemplo:
 * - Converter palavras em arrays de letras usando map gera List<String[]>
 * - Usar flatMap com Arrays::stream transforma em um stream único de letras (List<String>)
 */

public class StreamTest05 {
    public static void main(String[] args) {
        List<String> words = List.of("Gomu", "Gomu", "No", "Mi");
        String[] letters = words.get(0).split("");
        System.out.println(Arrays.toString(letters));

        List<String[]> collect = words.stream().map(w -> w.split("")).collect(Collectors.toList());
        Stream<String> stream = Arrays.stream(letters);
        List<String> letters2 = words.stream()
                .map(w -> w.split(""))
                .flatMap(Arrays::stream)
                .collect(Collectors.toList());
        System.out.println(letters2);
    }
}
