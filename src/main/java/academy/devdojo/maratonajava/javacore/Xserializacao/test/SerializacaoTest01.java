package academy.devdojo.maratonajava.javacore.Xserializacao.test;

import academy.devdojo.maratonajava.javacore.Xserializacao.dominio.Aluno;
import academy.devdojo.maratonajava.javacore.Xserializacao.dominio.Turma;

import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;

// Classe de teste para serialização e desserialização de objetos Java.
// Serialização permite salvar o estado de um objeto em um arquivo (ou outro meio).
// Desserialização permite recriar o objeto a partir desse arquivo.

// No exemplo, um objeto Aluno com referência a um objeto Turma é serializado e depois desserializado.

// Dicas importantes:
// 1. Classes dos objetos serializados precisam implementar Serializable.
// 2. Serializar objetos complexos com referências (como Aluno -> Turma) salva todo o grafo de objetos.
// 3. Use try-with-resources para garantir o fechamento dos streams.
// 4. Cuidado com versões diferentes da classe na hora de desserializar (serialVersionUID).
// 5. O caminho do arquivo deve existir (a pasta "pasta" precisa existir antes de salvar).

// Quando usar:
// - Salvar o estado de objetos para persistência simples.
// - Transferir objetos entre JVMs, sistemas distribuídos.
// - Cuidado com segurança e controle de versões em aplicações reais.

public class SerializacaoTest01 {
    public static void main(String[] args) {
        Aluno aluno = new Aluno(1L, "William Suane", "123412121");
        Turma turma = new Turma("Maratona Java Virado no Jiraya");
        aluno.setTurma(turma);
        serialize(aluno);
        deserialize();
    }

    private static void serialize(Aluno aluno) {
        Path path = Paths.get("pasta/aluno.ser");
        try (ObjectOutputStream oos = new ObjectOutputStream(Files.newOutputStream(path))) {
            oos.writeObject(aluno);
        } catch (IOException e) {
            e.printStackTrace();
        }
    }

    private static void deserialize() {
        Path path = Paths.get("pasta/aluno.ser");
        try (ObjectInputStream ois = new ObjectInputStream(Files.newInputStream(path))) {
            Aluno aluno = (Aluno) ois.readObject();
            System.out.println(aluno);
        } catch (IOException | ClassNotFoundException e) {
            e.printStackTrace();
        }
    }
}
