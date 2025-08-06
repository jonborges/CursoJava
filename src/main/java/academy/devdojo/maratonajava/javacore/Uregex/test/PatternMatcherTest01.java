package academy.devdojo.maratonajava.javacore.Uregex.test;

import java.util.regex.Matcher;
import java.util.regex.Pattern;

/*
 * Regex (Expressões Regulares) — O que é e quando usar
 *
 * O que é:
 * Regex é uma linguagem para definir padrões em textos, permitindo buscar, validar,
 * extrair ou substituir sequências de caracteres conforme regras específicas.
 *
 * Quando usar:
 * - Validar formatos (e-mails, telefones, senhas, etc.)
 * - Encontrar ocorrências específicas dentro de um texto
 * - Extrair partes de uma string com base em padrões
 * - Fazer substituições complexas em textos
 * - Processar e analisar dados em logs, arquivos e inputs variados
 */

public class PatternMatcherTest01 {
    public static void main(String[] args) {
        String regex = "aba";
//        String text = "abaaba";
        String text2 = "abababa";
        Pattern pattern = Pattern.compile(regex);
        Matcher matcher = pattern.matcher(text2);
        System.out.println("Text:  " + text2);
        System.out.println("Index: 0123456789");
        System.out.println("Regex: " + regex);
        System.out.println("Positions found");
        while (matcher.find()) {
            System.out.print(matcher.start() + " ");
        }
    }
}
