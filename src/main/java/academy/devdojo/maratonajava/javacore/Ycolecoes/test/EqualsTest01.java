package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import academy.devdojo.maratonajava.javacore.Ycolecoes.dominio.Smartphone;

/*
 * Exemplo: Teste do método equals em objetos personalizados
 *
 * Objetivo:
 * Demonstrar a importância de sobrescrever o método equals para comparar objetos
 * baseando-se em atributos relevantes e não na referência de memória.
 *
 * O que está sendo feito:
 * - Criam-se dois objetos Smartphone com o mesmo número de série (serialNumber),
 *   mas com nomes diferentes.
 * - O método equals é chamado para comparar esses dois objetos.
 * - Se equals estiver sobrescrito corretamente, a comparação considerará os objetos iguais
 *   se seus serialNumbers forem iguais, mesmo que os nomes sejam diferentes.
 * - Caso contrário, a comparação será falsa, pois o padrão equals compara referências.
 *
 * Quando usar:
 * - Sempre que precisar comparar objetos para igualdade lógica, e não apenas por referência.
 * - Para coleções que dependem de equals (ex: List.contains, Set, Map keys).
 *
 * Observação:
 * - É recomendável sobrescrever também o método hashCode junto com equals para garantir
 *   comportamento correto em coleções baseadas em hash.
 */

public class EqualsTest01 {
    public static void main(String[] args) {
        Smartphone s1 = new Smartphone("1ABC1", "iPhone");
        Smartphone s2 = new Smartphone("1ABC1", "Pixel");
        System.out.println(s1.equals(s2));
    }
}
