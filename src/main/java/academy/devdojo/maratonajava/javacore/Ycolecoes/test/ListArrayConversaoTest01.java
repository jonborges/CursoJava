package academy.devdojo.maratonajava.javacore.Ycolecoes.test;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

/*
 * Exemplo de conversão entre List e Array em Java
 *
 * Objetivo:
 * Demonstrar como converter uma List para um Array e vice-versa,
 * além das diferenças entre listas fixas (Arrays.asList) e listas mutáveis (ArrayList).
 *
 * O que acontece:
 * - Converte-se uma List<Integer> para um Integer[] usando toArray.
 * - Cria-se um array Integer[] e converte para List usando Arrays.asList,
 *   que gera uma lista fixa (tamanho fixo e que reflete o array original).
 * - Modificar a lista fixa altera o array original, mas não é possível adicionar novos elementos.
 * - Para ter uma lista mutável, cria-se um novo ArrayList a partir da lista fixa.
 *
 * Quando usar:
 * - Quando precisar interoperar entre APIs que usam arrays e coleções.
 * - Quando precisar modificar a lista depois de criada (usar ArrayList).
 * - Quando a lista deve ser fixa e refletir diretamente um array, usar Arrays.asList.
 *
 * Benefícios:
 * - Facilita integração entre APIs e manipulação de dados.
 * - Ajuda a entender limitações e diferenças entre diferentes tipos de coleções.
 */

public class ListArrayConversaoTest01 {
    public static void main(String[] args) {
        List<Integer> numbers = new ArrayList<>();
        numbers.add(1);
        numbers.add(2);
        numbers.add(3);
        Integer[] listToArray = numbers.toArray(new Integer[0]);
        System.out.println(Arrays.toString(listToArray));
        System.out.println("--------------");
        Integer[] numbersArray = new Integer[3];
        numbersArray[0] = 1;
        numbersArray[1] = 2;
        numbersArray[2] = 3;

        List<Integer> arrayToList = Arrays.asList(numbersArray);
        arrayToList.set(0, 12);
        System.out.println(Arrays.toString(numbersArray));
        System.out.println(arrayToList);

        System.out.println("--------------");
        List<Integer> numbersList = new ArrayList<>(Arrays.asList(numbersArray));
        numbersList.add(15);
        System.out.println(numbersList);

        List<String> strings = Arrays.asList("1", "2");

    }
}
