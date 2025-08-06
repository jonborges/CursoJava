package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import java.util.HashMap;
import java.util.Map;

/*
 * Demonstração básica do uso de Map com HashMap.
 *
 * O que acontece:
 * - Criamos um HashMap que mapeia String para String.
 * - Inserimos pares chave-valor, onde as chaves são "teklado", "mouze", "vc", "vc2" e os valores são suas correções.
 * - Imprimimos o mapa completo, que exibe as entradas (não necessariamente na ordem de inserção, pois HashMap não mantém ordem).
 * - Iteramos pelas chaves (keySet) e para cada chave recuperamos e imprimimos o valor correspondente.
 * - Iteramos pelos valores diretamente (values), imprimindo-os.
 * - Iteramos pelas entradas (entrySet), que contêm chave e valor, imprimindo ambos juntos.
 *
 * Quando usar:
 * - Use Map quando quiser associar pares chave-valor e precisar de acesso rápido pelo valor da chave.
 * - HashMap é ideal para buscas rápidas e quando a ordem dos elementos não importa.
 * - Use keySet() para iterar somente pelas chaves, values() para os valores e entrySet() para acessar chave e valor juntos eficientemente.
 *
 * Observações:
 * - Ao imprimir o mapa diretamente, a saída é gerada via método toString, que mostra todas as entradas.
 * - A ordem dos elementos pode variar a cada execução (pois HashMap não é ordenado).
 */

public class MapTest01 {
    public static void main(String[] args) {
        Map<String, String> map = new HashMap<>();
        map.put("teklado", "teclado");
        map.put("mouze", "mouse");
        map.put("vc", "você");
        map.put("vc2", "você");
        System.out.println(map);
        for (String key : map.keySet()) {
            System.out.println(key + " : " + map.get(key));
        }

        System.out.println("--------------");

        for (String value : map.values()) {
            System.out.println(value);
        }

        System.out.println("--------------");
        for (Map.Entry<String, String> entry : map.entrySet()) {
            System.out.println(entry.getKey() + " - " + entry.getValue());
        }

    }
}
