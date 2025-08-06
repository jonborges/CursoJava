package academy.devdojo.maratonajava.javacore.Wnio.test;

import java.io.IOException;
import java.nio.file.*;
import java.nio.file.attribute.BasicFileAttributes;

// Classe que estende SimpleFileVisitor para visitar arquivos no sistema de arquivos
// Usa PathMatcher com padrão glob para encontrar arquivos que contenham "Test" no nome e tenham extensão .java ou .class
// Método visitFile é chamado para cada arquivo visitado; se o arquivo casar com o padrão, imprime o nome do arquivo
// Método walkFileTree faz uma varredura recursiva a partir do diretório raiz especificado, aplicando o visitante personalizado

// Quando usar:
// - Para buscar arquivos que correspondam a padrões específicos recursivamente em diretórios
// - Para implementar operações personalizadas durante a navegação de diretórios, como filtro, cópia ou exclusão

// Dicas:
// - Usar glob "**/Test.{java,class}" para buscar em qualquer subdiretório arquivos com "Test" no nome e extensões específicas
// - SimpleFileVisitor facilita a navegação e o tratamento de arquivos/diretórios com métodos sobrecarregados
// - Pode-se customizar visitFile, preVisitDirectory, postVisitDirectory para lógica diferente durante a visita

class FindAllTestJavaOrClass extends SimpleFileVisitor<Path> {
    private PathMatcher matcher = FileSystems.getDefault().getPathMatcher("glob:**/*Test*.{java,class}");

    @Override
    public FileVisitResult visitFile(Path file, BasicFileAttributes attrs) {
        if (matcher.matches(file)) {
            System.out.println(file.getFileName());
        }
        return FileVisitResult.CONTINUE;
    }
}

public class PathMatcherTest02 {
    public static void main(String[] args) throws IOException {
        Path root = Paths.get(".");
        Files.walkFileTree(root, new FindAllTestJavaOrClass());
    }
}
