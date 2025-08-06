package academy.devdojo.maratonajava.javacore.Vio.test;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileReader;
import java.io.IOException;

// Cria um objeto File para representar o arquivo a ser lido
// Usa FileReader e BufferedReader para leitura eficiente de texto
// Loop para ler linha por linha até o final do arquivo
// Imprime cada linha no console
// Try-with-resources garante que FileReader e BufferedReader sejam fechados automaticamente
// Captura exceções de IO e imprime o stack trace caso ocorra erro

public class BufferedReaderTest01 {
    public static void main(String[] args) {
        File file = new File("file.txt");
        try (FileReader fr = new FileReader(file);
             BufferedReader br = new BufferedReader(fr)) {
            String line;
            while ((line = br.readLine()) != null) {
                System.out.println(line);
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
