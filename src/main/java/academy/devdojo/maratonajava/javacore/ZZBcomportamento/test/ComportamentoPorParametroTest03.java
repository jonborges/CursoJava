package academy.devdojo.maratonajava.javacore.ZZBcomportamento.test;

import academy.devdojo.maratonajava.javacore.ZZBcomportamento.dominio.Car;
import academy.devdojo.maratonajava.javacore.ZZBcomportamento.interfaces.CarPredicate;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Predicate;

/*
 * Demonstrativo: Comportamento por parâmetro com uso de Predicate genérico
 *
 * 💡 Objetivo:
 * Mostrar como aplicar o conceito de "comportamento por parâmetro" usando
 * a interface funcional `Predicate<T>` da biblioteca Java.
 *
 * ✅ O que está sendo feito:
 * - Criação de um método `filter` genérico, que pode receber qualquer tipo de lista (List<T>).
 * - Esse método aceita uma função `Predicate<T>` (comportamento passado por parâmetro)
 *   que define a lógica de filtragem.
 * - Exemplo 1: Filtrar carros verdes, vermelhos e fabricados antes de 2015.
 * - Exemplo 2: Reutilização do mesmo método para filtrar uma lista de números inteiros pares.
 *
 * 🧠 Benefícios:
 * - Reduz duplicação de código (não é mais necessário criar métodos como `filterGreenCar`, `filterRedCar`, etc.).
 * - Facilita a reutilização da lógica com qualquer tipo de dado (Car, Integer, etc.).
 * - Explora o poder das interfaces funcionais e programação funcional no Java moderno (a partir do Java 8).
 */

public class ComportamentoPorParametroTest03 {
    private static List<Car> cars = List.of(new Car("green", 2011), new Car("black", 1998), new Car("red", 2019));

    public static void main(String[] args) {

        List<Car> greenCars = filter(cars, car -> car.getColor().equals("green"));
        List<Car> redCars = filter(cars, car -> car.getColor().equals("red"));
        List<Car> yearBeforeCars = filter(cars, car -> car.getYear() < 2015);
        System.out.println(greenCars);
        System.out.println(redCars);
        System.out.println(yearBeforeCars);
        List<Integer> nums = List.of(1, 2, 3, 4, 5, 6, 7, 8, 9, 10);
        System.out.println(filter(nums, num -> num % 2 == 0));
    }

    private static <T> List<T> filter(List<T> list, Predicate<T> predicate) {
        List<T> filteredList = new ArrayList<>();
        for (T e : list) {
            if (predicate.test(e)) {
                filteredList.add(e);
            }
        }
        return filteredList;
    }
}