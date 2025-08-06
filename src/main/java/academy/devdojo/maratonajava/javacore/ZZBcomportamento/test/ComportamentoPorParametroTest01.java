package academy.devdojo.maratonajava.javacore.ZZBcomportamento.test;

import academy.devdojo.maratonajava.javacore.ZZBcomportamento.dominio.Car;

import java.util.ArrayList;
import java.util.List;

/*
 * Exemplo de "Comportamento por Parâmetro" em Java
 *
 * Objetivo:
 * Demonstrar como filtrar uma lista de objetos (Carros) com base em diferentes critérios,
 * evoluindo de métodos específicos para métodos mais genéricos e reutilizáveis.
 *
 * Por que usar:
 * - Evita duplicação de código (como vários métodos parecidos para cada tipo de filtro).
 * - Torna o código mais flexível e reutilizável.
 * - Permite passar o comportamento (a lógica do filtro) como parâmetro, em vez de criar novos métodos.
 *
 * Explicação básica:
 * Inicialmente, o código possui métodos fixos como 'filterGreenCar' ou 'filterRedCar'.
 * Em seguida, evolui para métodos que aceitam parâmetros como cor ou ano.
 * O próximo passo seria usar interfaces funcionais (ex: Predicate<Car>) e lambdas
 * para tornar o método de filtragem totalmente genérico e dinâmico.
 */

public class ComportamentoPorParametroTest01 {
    private static List<Car> cars = List.of(new Car("green", 2011), new Car("black", 1998), new Car("red", 2019));

    public static void main(String[] args) {
        System.out.println(filterGreenCar(cars));
        System.out.println(filterRedCar(cars));
        System.out.println(filterCarByColor(cars, "green"));
        System.out.println(filterCarByColor(cars, "red"));
        System.out.println("---");
        System.out.println(filterByYearBefore(cars, 2015));
    }

    private static List<Car> filterGreenCar(List<Car> cars) {
        List<Car> filteredCar = new ArrayList<>();
        for (Car car : cars) {
            if (car.getColor().equals("green")) {
                filteredCar.add(car);
            }
        }
        return filteredCar;
    }

    private static List<Car> filterRedCar(List<Car> cars) {
        List<Car> filteredCar = new ArrayList<>();
        for (Car car : cars) {
            if (car.getColor().equals("red")) {
                filteredCar.add(car);
            }
        }
        return filteredCar;
    }

    private static List<Car> filterCarByColor(List<Car> cars, String color) {
        List<Car> filteredCar = new ArrayList<>();
        for (Car car : cars) {
            if (car.getColor().equals(color)) {
                filteredCar.add(car);
            }
        }
        return filteredCar;
    }

    private static List<Car> filterByYearBefore(List<Car> cars, int year) {
        List<Car> filteredCar = new ArrayList<>();
        for (Car car : cars) {
            if (car.getYear() < year) {
                filteredCar.add(car);
            }
        }
        return filteredCar;
    }
}
