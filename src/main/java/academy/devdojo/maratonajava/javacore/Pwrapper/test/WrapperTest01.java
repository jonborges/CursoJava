package academy.devdojo.maratonajava.javacore.Pwrapper.test;

/*
 * Wrapper Classes — O que são e quando usar
 *
 * O que é:
 * Wrapper classes são classes que "embrulham" os tipos primitivos em objetos.
 * Exemplos: Integer para int, Double para double, Boolean para boolean, etc.
 * Elas permitem que tipos primitivos sejam usados como objetos, habilitando recursos
 * como armazenamento em coleções que trabalham com objetos (ex: List<Integer>).
 * Também suportam autoboxing (conversão automática de primitivo para objeto) e unboxing
 * (o contrário).
 *
 * Quando usar:
 * - Quando precisar armazenar valores primitivos em coleções genéricas (ex: List, Set)
 * - Quando for necessário usar métodos utilitários das wrappers, como parseInt, isDigit, etc.
 * - Para aproveitar a interoperabilidade entre tipos primitivos e objetos via autoboxing/unboxing
 */

public class WrapperTest01 {
    public static void main(String[] args) {
        byte byteP = 1;
        short shortP = 1;
        int intP = 1;
        long longP = 10L;
        float floatP = 10F;
        double doubleP = 10D;
        char charP = 'W';
        boolean booleanP = false;

        Byte byteW = 1;
        Short shortW = 1;
        Integer intW = 1; // autoboxing or boxing
        Long longW = 10L;
        Float floatW = 10F;
        Double doubleW = 10D;
        Character charW = 'W';
        Boolean booleanW = false;

        int i = intW; // unboxing
        Integer intW2 = Integer.parseInt("1");
        Boolean isTrue = Boolean.parseBoolean(null);
        System.out.println(isTrue);

        System.out.println(Character.isDigit('A'));
        System.out.println(Character.isDigit('9'));
        System.out.println(Character.isLetterOrDigit('!'));
        System.out.println(Character.isUpperCase('A'));
        System.out.println(Character.isLowerCase('a'));
        System.out.println(Character.toUpperCase('a'));
        System.out.println(Character.toLowerCase('A'));
    }
}
