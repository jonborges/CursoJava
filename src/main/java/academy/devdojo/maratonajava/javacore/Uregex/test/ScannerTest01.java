package academy.devdojo.maratonajava.javacore.Uregex.test;

/*
 * Scanner (com String.split) — O que é e quando usar
 *
 * O que é:
 * Scanner aqui se refere à técnica simples de dividir strings usando delimitadores,
 * como vírgulas, para separar partes do texto em um array.
 *
 * Quando usar:
 * - Quando precisar separar dados simples formatados, como listas separadas por vírgula
 * - Para processar textos ou inputs básicos onde os dados são estruturados por um separador fixo
 * - Quando não precisa de parsing complexo, apenas divisão rápida de strings
 */

public class ScannerTest01 {
    public static void main(String[] args) {
        String text = "Levi, Eren, Mikasa, true, 200";
        String[] names = text.split(",");
        for (String name : names) {
            System.out.println(name.trim());
        }
    }
}
