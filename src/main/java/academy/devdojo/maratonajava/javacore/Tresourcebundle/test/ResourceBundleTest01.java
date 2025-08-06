package academy.devdojo.maratonajava.javacore.Tresourcebundle.test;

import java.util.Locale;
import java.util.ResourceBundle;

/*
 * ResourceBundle — O que é e quando usar
 *
 * O que é:
 * ResourceBundle é uma classe usada para carregar arquivos de propriedades (.properties)
 * que armazenam textos localizados para diferentes idiomas e regiões (locales).
 * Permite a internacionalização (i18n) da aplicação, buscando a mensagem adequada
 * conforme o Locale configurado.
 *
 * Quando usar:
 * - Para criar aplicações multilíngues que exibem textos diferentes conforme o idioma do usuário
 * - Quando quiser separar o conteúdo textual da lógica do programa para facilitar manutenção
 * - Para carregar mensagens, labels, erros e outros textos em múltiplos idiomas sem precisar recompilar
 */

public class ResourceBundleTest01 {
    public static void main(String[] args) {
        System.out.println(Locale.getDefault());
        ResourceBundle bundle = ResourceBundle.getBundle("messages", new Locale("en", "US"));
        System.out.println(bundle.getString("hello"));
        System.out.println(bundle.getString("good.morning"));
        System.out.println(bundle.getString("hi"));
        bundle = ResourceBundle.getBundle("messages", new Locale("pt", "BR"));
        System.out.println(bundle.getString("hello"));
        System.out.println(bundle.getString("good.morning"));
        // Locale("fr", "CA")
        //messages_fr_CA.properties
        //messages_fr.properties
        //messages_en_US.properties
        //messages_en.properties
        //messages.properties
        System.out.println(bundle.getString("hi"));
    }
}
