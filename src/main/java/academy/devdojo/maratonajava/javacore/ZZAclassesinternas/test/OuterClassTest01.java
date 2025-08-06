package academy.devdojo.maratonajava.javacore.ZZAclassesinternas.test;

/*
 * Exemplo: Classes Internas (Inner Classes) no Java
 *
 * Objetivo:
 * Demonstrar o uso de classes internas (não estáticas) e como elas acessam os membros da classe externa.
 *
 * O que está sendo feito:
 * - A classe `OuterClassTest01` possui um atributo `name`.
 * - A classe `Inner` está definida dentro da `OuterClassTest01`.
 * - A classe interna consegue acessar diretamente os membros da classe externa, incluindo variáveis privadas.
 * - No método `main`, duas instâncias da classe interna são criadas e utilizadas para imprimir:
 *   - O atributo da classe externa.
 *   - A referência `this` da classe interna e da externa.
 *
 * Quando usar:
 * - Quando você precisa de uma classe fortemente ligada à instância da classe externa.
 * - Quando a classe interna não faz sentido existir sozinha fora da classe externa.
 * - Para melhorar a organização e encapsulamento de código que está logicamente relacionado.
 * - Em estruturas como event listeners, builders, ou para implementar funcionalidades auxiliares de uma classe.
 *
 * Benefícios:
 * - Encapsula lógica que pertence exclusivamente a uma classe.
 * - Permite acesso direto aos membros da classe externa, mesmo se forem private.
 * - Facilita a leitura e manutenção de código que tem relação lógica próxima.
 */

public class OuterClassTest01 {
    private String name = "Monkey D. Luffy";

    class Inner {
        private void printOuterClassAttribute() {
            System.out.println(name);
            System.out.println(this);
            System.out.println(OuterClassTest01.this);
        }
    }

    public static void main(String[] args) {
        OuterClassTest01 outerClass = new OuterClassTest01();
        Inner inner = outerClass.new Inner();
        Inner inner2 = new OuterClassTest01().new Inner();
        inner.printOuterClassAttribute();
        inner2.printOuterClassAttribute();
    }
}
