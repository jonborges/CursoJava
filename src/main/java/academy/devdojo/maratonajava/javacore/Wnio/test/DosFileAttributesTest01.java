package academy.devdojo.maratonajava.javacore.Wnio.test;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.DosFileAttributeView;
import java.nio.file.attribute.DosFileAttributes;

// Exemplo de uso de DosFileAttributes e DosFileAttributeView para manipulação de atributos do sistema de arquivos DOS (Windows)

// Define o caminho do arquivo "pasta/teste.txt"
// Verifica se o arquivo não existe e cria-o se necessário
// Usa Files.readAttributes para ler os atributos do arquivo no formato DOS
// Imprime se o arquivo está oculto (hidden) e se é somente leitura (readOnly)

// Usa DosFileAttributeView para alterar os atributos do arquivo
// Altera para oculto (setHidden(true)) e somente leitura (setReadOnly(true))
// Lê novamente os atributos para confirmar as alterações e imprime os valores

// Quando usar:
// - Em sistemas Windows para manipular atributos específicos do sistema de arquivos DOS
// - Para marcar arquivos como ocultos, somente leitura, sistema, ou arquivo de arquivamento

// Dicas:
// - Funciona somente em sistemas que suportam atributos DOS, como Windows
// - Para outros sistemas, usar PosixFileAttributeView para atributos POSIX (Linux, Mac)
// - Lembre-se de tratar possíveis exceções ao manipular atributos de arquivos

public class DosFileAttributesTest01 {
    public static void main(String[] args) throws IOException {
        Path path = Paths.get("pasta/teste.txt");
        if (Files.notExists(path)) Files.createFile(path);
        DosFileAttributes dosFileAttributes = Files.readAttributes(path, DosFileAttributes.class);
        System.out.println(dosFileAttributes.isHidden());
        System.out.println(dosFileAttributes.isReadOnly());

        DosFileAttributeView fileAttributeView = Files.getFileAttributeView(path, DosFileAttributeView.class);
        fileAttributeView.setHidden(true);
        fileAttributeView.setReadOnly(true);
        System.out.println(fileAttributeView.readAttributes().isHidden());
        System.out.println(fileAttributeView.readAttributes().isReadOnly());
    }
}
