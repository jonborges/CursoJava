package academy.devdojo.maratonajava.javacore.Wnio.test;

import java.nio.file.Path;
import java.nio.file.Paths;

// Caminho base do projeto
// Caminho relativo que inclui diretórios pai ("..")
// Cria um Path combinando o diretório base com o caminho relativo
// Imprime o caminho bruto (com "..")
// Normaliza o caminho removendo redundâncias como "." e ".."
// Exemplo de caminho com diretórios atuais representados por "."
// Imprime o caminho com os "." ainda presentes
// Normaliza o caminho removendo os "." redundantes

// Quando usar normalize:
// - Para limpar caminhos que contenham "." ou ".."
// - Para evitar erros ao manipular paths relativos e absolutos

// Dica:
// - normalize não verifica existência do arquivo, apenas limpa o caminho
// - Combine com toAbsolutePath() para caminho completo e correto

public class NormalizeTest01 {
    public static void main(String[] args) {
        String directoryProject = "home/william/dev";
        String arquivoTxt = "../../arquivo.txt";
        Path path1 = Paths.get(directoryProject, arquivoTxt);
        System.out.println(path1);
        System.out.println(path1.normalize());
        Path path2 = Paths.get("/home/./william/./dev/");
        System.out.println(path2);
        System.out.println(path2.normalize());
    }
}
