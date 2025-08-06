package academy.devdojo.maratonajava.javacore.ZZBcomportamento.test;

import academy.devdojo.maratonajava.javacore.ZZBcomportamento.dominio.Car;
import academy.devdojo.maratonajava.javacore.ZZBcomportamento.interfaces.CarPredicate;

import java.util.ArrayList;
import java.util.List;

/*
 * Exemplo avançado de "Comportamento por Parâmetro" com Interface Funcional e Lambda
 *
 * Objetivo:
 * Demonstrar como tornar a lógica de filtragem de objetos (Carros) totalmente flexível,
 * usando uma interface funcional (CarPredicate) e expressões lambda.
 *
 * Por que usar:
 * - Permite passar a lógica (comportamento) como parâmetro.
 * - Elimina a necessidade de múltiplos métodos de filtragem.
 * - Reduz o acoplamento e melhora a reutilização do código.
 * - Facilita o uso de lambdas, tornando o código mais enxuto e legível.
 *
 * Explicação básica:
 * A interface `CarPredicate` define um único método `test(Car car)`.
 * O método `filter` recebe uma lista de carros e um comportamento (implementado via lambda ou classe anônima),
 * e retorna apenas os carros que satisfazem essa condição.
 *
 * Esse padrão é muito usado com Streams e APIs funcionais no Java moderno.
 */

public class ComportamentoPorParametroTest02 {
    private static List<Car> cars = List.of(new Car("green", 2011), new Car("black", 1998), new Car("red", 2019));

    public static void main(String[] args) {
//        List<Car> greenCars = filter(cars, new CarPredicate() {
//            @Override
//            public boolean test(Car car) {
//                return car.getColor().equals("green");
//            }
//        });
        List<Car> greenCars = filter(cars, car -> car.getColor().equals("green"));
        List<Car> redCars = filter(cars, car -> car.getColor().equals("red"));
        List<Car> yearBeforeCars = filter(cars, car -> car.getYear() < 2015);
        System.out.println(greenCars);
        System.out.println(redCars);
        System.out.println(yearBeforeCars);
    }

    private static List<Car> filter(List<Car> cars, CarPredicate carPredicate) {
        List<Car> filteredCar = new ArrayList<>();
        for (Car car : cars) {
            if (carPredicate.test(car)) {
                filteredCar.add(car);
            }
        }
        return filteredCar;
    }
}