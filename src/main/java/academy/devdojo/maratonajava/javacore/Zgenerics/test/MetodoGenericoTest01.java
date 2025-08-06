package academy.devdojo.maratonajava.javacore.Zgenerics.test;

import academy.devdojo.maratonajava.javacore.Zgenerics.dominio.Barco;

import java.util.List;

/*
 * Exemplo: Método Genérico em Java
 *
 * Objetivo:
 * Demonstrar o uso de métodos genéricos para criar listas contendo objetos de qualquer tipo.
 *
 * O que está sendo feito:
 * - O método `criarArrayComUmObjeto` recebe um parâmetro genérico `T` e retorna uma lista imutável contendo esse objeto.
 * - No `main`, é criado um objeto do tipo `Barco` e passado para o método genérico, que retorna uma lista de barcos.
 * - O uso de generics permite que o método funcione com qualquer tipo, garantindo segurança de tipo em tempo de compilação.
 *
 * Quando usar:
 * - Quando você precisa escrever métodos ou classes que funcionam com vários tipos de dados.
 * - Para evitar duplicação de código para diferentes tipos e manter segurança de tipo.
 * - Em coleções e estruturas de dados que precisam ser flexíveis para diferentes tipos de objetos.
 *
 * Benefícios:
 * - Código reutilizável para múltiplos tipos.
 * - Segurança em tempo de compilação evitando casts desnecessários.
 * - Melhora a legibilidade e manutenção do código.
 */

public class MetodoGenericoTest01 {
    public static void main(String[] args) {
        List<Barco> barcoList = criarArrayComUmObjeto(new Barco("Canoa"));
        System.out.println(barcoList);
    }

    private static <T> List<T> criarArrayComUmObjeto(T t) {
        return List.of(t);
    }
//    private static <T extends Comparable<T>> List<T> criarArrayComDoisObjeto(T t) {
//        return List.of(t);
//    }
}
