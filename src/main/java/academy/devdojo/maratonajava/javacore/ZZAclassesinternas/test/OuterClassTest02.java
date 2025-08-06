package academy.devdojo.maratonajava.javacore.ZZAclassesinternas.test;

/*
 * Exemplo: Classes Locais em Java
 *
 * Objetivo:
 * Demonstrar o uso de classes locais, que são definidas dentro de métodos e podem acessar variáveis do escopo do método.
 *
 * O que está sendo feito:
 * - A classe `OuterClassTest02` possui um método `print` que declara uma classe local `LocalClass`.
 * - A classe local `LocalClass` tem um método `printLocal` que imprime:
 *    - O parâmetro final do método `print`.
 *    - Variáveis da classe externa e do método, inclusive `name` e `lastName`.
 * - No final do método, a classe local é instanciada e seu método é chamado.
 * - No `main`, o método `print` é chamado com um argumento.
 *
 * Quando usar:
 * - Quando a classe é usada apenas dentro de um método específico e não precisa ser visível fora dele.
 * - Para organizar melhor código que está relacionado a uma operação local e não faz sentido ser uma classe externa.
 * - Quando precisa acessar variáveis locais finais (ou efetivamente finais) do método.
 *
 * Benefícios:
 * - Mantém o escopo restrito, melhorando o encapsulamento.
 * - Facilita a organização e legibilidade ao agrupar código relacionado dentro do método.
 * - Pode acessar variáveis do método, desde que sejam finais ou efetivamente finais.
 */

public class OuterClassTest02 {
    private String name = "Midoriya";

    void print(final String param) {
        final String lastName = "Izuku";

        class LocalClass {
            public void printLocal() {
                System.out.println(param);
                System.out.println(name + " " + lastName);
            }
        }
        new LocalClass().printLocal();
    }

    public static void main(String[] args) {
        OuterClassTest02 outer = new OuterClassTest02();
        outer.print("DevDojo");
    }
}
