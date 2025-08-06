package academy.devdojo.maratonajava.javacore.Wnio.test;

import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.PathMatcher;
import java.nio.file.Paths;

// Cria Paths representando arquivos em diferentes subpastas
// Testa se o arquivo corresponde a um padrão glob específico
// Padrão glob ".bkp": arquivos na pasta atual com extensão .bkp
// Padrão glob "**/.bkp": arquivos com extensão .bkp em qualquer subpasta
// Padrão glob "/*.{bkp,txt,java}": arquivos com extensões bkp, txt ou java em qualquer subpasta
// Padrão glob "/*.???": arquivos com qualquer extensão de 3 caracteres
// Padrão glob "**/file.????": arquivo chamado "file" com extensão de 4 caracteres em qualquer subpasta

// Quando usar PathMatcher:
// - Para filtrar arquivos e diretórios por padrão (wildcards) de forma flexível
// - Para validar nomes de arquivos antes de processá-los
// - Para usar padrões glob ou regex em operações com arquivos

// Dica:
// - Padrões glob são mais simples que regex e indicados para nomes e extensões
// - "**" significa qualquer nível de subpasta, "*" qualquer sequência de caracteres
// - Combine com DirectoryStream para listar arquivos que casem com o padrão

public class PathMatcherTest01 {
    public static void main(String[] args) {
        Path path1 = Paths.get("pasta/subpasta/file.bkp");
        Path path2 = Paths.get("pasta/subpasta/file.txt");
        Path path3 = Paths.get("pasta/subpasta/file.java");
        matches(path1, "glob:*.bkp");
        matches(path1, "glob:**/*.bkp");
        matches(path1, "glob:**/*.{bkp,txt,java}");
        matches(path2, "glob:**/*.{bkp,txt,java}");
        matches(path3, "glob:**/*.{bkp,txt,java}");
        matches(path1, "glob:**/*.???");
        matches(path2, "glob:**/*.???");
        matches(path3, "glob:**/*.???");
        matches(path3, "glob:**/file.????");
    }

    private static void matches(Path path, String glob) {
        PathMatcher matcher = FileSystems.getDefault().getPathMatcher(glob);
        System.out.println(glob + ": " + matcher.matches(path));
    }
}
