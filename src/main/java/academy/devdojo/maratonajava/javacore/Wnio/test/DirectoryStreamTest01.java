package academy.devdojo.maratonajava.javacore.Wnio.test;

import java.io.IOException;
import java.nio.file.DirectoryStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// Exemplo de uso de DirectoryStream para listar arquivos e pastas de um diretório

// Define o diretório atual (".") como Path
// Usa Files.newDirectoryStream para abrir um stream de diretório, que é um recurso que deve ser fechado após uso
// Itera sobre cada Path dentro do stream e imprime o nome do arquivo ou pasta (getFileName)
// Tratamento de exceção IOException para capturar erros de acesso ao diretório

// Quando usar:
// - Para listar arquivos e diretórios de forma eficiente, especialmente em diretórios grandes
// - Quando quiser iterar sobre o conteúdo de uma pasta sem carregar tudo na memória de uma vez

// Dicas:
// - DirectoryStream implementa AutoCloseable, então use try-with-resources para fechar automaticamente
// - Você pode passar filtros para newDirectoryStream para listar arquivos específicos (ex: "*.txt")
// - Para operações recursivas, combine com Files.walk ou outras APIs do NIO.2

public class DirectoryStreamTest01 {
    public static void main(String[] args) {
        Path dir = Paths.get(".");
        try (DirectoryStream<Path> stream = Files.newDirectoryStream(dir)) {
            for (Path path : stream) {
                System.out.println(path.getFileName());
            }
        } catch (IOException e) {
            e.printStackTrace();
        }
    }
}
