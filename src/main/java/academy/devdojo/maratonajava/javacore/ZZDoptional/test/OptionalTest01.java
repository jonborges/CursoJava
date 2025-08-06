package academy.devdojo.maratonajava.javacore.ZZDoptional.test;

import java.util.List;
import java.util.Optional;

/// Para que serve: Optional
/// Quando usar: Para evitar uso de null

/// Para que serve: of()
/// Quando usar: Valor garantidamente não nulo

/// Para que serve: ofNullable()
/// Quando usar: Valor pode ser nulo

/// Para que serve: empty()
/// Quando usar: Representar ausência de valor

/// Para que serve: orElse()
/// Quando usar: Definir valor padrão

/// Para que serve: ifPresent()
/// Quando usar: Executar algo se valor existir

/// Para que serve: findName()
/// Quando usar: Buscar nome com retorno seguro

public class OptionalTest01 {
    public static void main(String[] args) {
        Optional<String> o1 = Optional.of("DevDojo");
        Optional<String> o2 = Optional.ofNullable(null);
        Optional<String> o3 = Optional.empty();

        System.out.println(o1);
        System.out.println(o2);
        System.out.println(o3);
        System.out.println("-------");

        Optional<String> nameOptional = findName("William");
        String empty = nameOptional.orElse("EMPTY");
        System.out.println(empty);
        nameOptional.ifPresent(s -> System.out.println(s.toUpperCase()));

    }

    private static Optional<String> findName(String name) {
        List<String> list = List.of("William", "DevDojo");
        int i = list.indexOf(name);
        if (i != -1) {
            return Optional.of(list.get(i));
        }
        return Optional.empty();
    }
}
