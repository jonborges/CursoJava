package academy.devdojo.maratonajava.javacore.Wnio.test;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.attribute.FileTime;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

// Teste para manipulação de atributos básicos de arquivos usando java.io.File e java.nio.file.Files

// Cria um LocalDateTime com 10 dias atrás para definir a data de modificação dos arquivos
// Usa File para criar um arquivo e setar a sua última modificação usando setLastModified
// Usa Path e Files para criar outro arquivo e modificar a sua última modificação usando FileTime
// Verifica se o arquivo é gravável, legível e executável com Files.isWritable, isReadable e isExecutable

// Quando usar:
// - Para acessar e modificar atributos básicos de arquivos no sistema
// - Para verificar permissões e propriedades do arquivo antes de operações
// - Files oferece métodos mais modernos e flexíveis comparado à classe File

// Dicas:
// - Certifique-se que as pastas ("pasta2") existem antes de criar arquivos nelas
// - Use FileTime para manipular carimbos de tempo de arquivos com precisão
// - Métodos como setLastModified podem retornar false se não tiver permissão

public class BasicFileAttributesTest01 {
    public static void main(String[] args) throws IOException {
        //BasicFileAttributes, DosFileAttributes, PosixFileAttributes
        LocalDateTime dateTime = LocalDateTime.now().minusDays(10);
        File file = new File("pasta2/novo.txt");
        boolean isCreated = file.createNewFile();
        boolean isModified = file.setLastModified(dateTime.toInstant(ZoneOffset.UTC).toEpochMilli());

        Path path = Paths.get("pasta2/novo_path.txt");
        Files.createFile(path);
        FileTime fileTime = FileTime.from(dateTime.toInstant(ZoneOffset.UTC));
        Files.setLastModifiedTime(path, fileTime);
        System.out.println(Files.isWritable(path));
        System.out.println(Files.isReadable(path));
        System.out.println(Files.isExecutable(path));
    }
}
