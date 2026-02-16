import java.util.*;
import java.util.stream.Collectors;

public class Task4 {
    public static void main(String[] args) {

        //список машин
        List<Car> cars = Arrays.asList(
                new Car("VIN001", "Camry", "Toyota", 2020, 45000, 25000),
                new Car("VIN002", "X5", "BMW", 2022, 12000, 45000),
                new Car("VIN003", "A6", "Audi", 2021, 60000, 35000),
                new Car("VIN004", "Model 7", "Tesla", 2023, 5000, 80000),
                new Car("VIN005", "E63S", "Mercedes", 2019, 55000, 18000),
                new Car("VIN006", "Priora", "Lada", 2022, 15000, 28000),
                new Car("VIN007", "X3", "BMW", 2021, 48000, 38000)
        );

        //фильтрация по пробегу
        System.out.println("\nМашины с пробегом меньше 50000 км: ");
        cars.stream()
                .filter(car -> car.getMileage() < 50000)
                .forEach(System.out::println);


        //сорт по цене и вывод топ-3
        System.out.println("\n \n \nТоп-3 самых дорогих машин: ");
        cars.stream()
                .sorted((c1, c2) -> Double.compare(c2.getPrice(), c1.getPrice()))
                .limit(3)
                .forEach(System.out::println);


        //ср пробег
        double averageMileage = cars.stream()
                .mapToInt(Car::getMileage)
                .average()
                .orElse(0);

        System.out.printf("\n\n\nСредний пробег всех машин: %.0f км\n", averageMileage);


        //группируем по производителю
        Map<String, List<Car>> carsByManufacturer = cars.stream()
                .collect(Collectors.groupingBy(Car::getManufacturer));

        System.out.println("\n\n\nМашины, сгруппированные по производителю: ");
        carsByManufacturer.forEach((manufacturer, carList) -> {
            System.out.println(manufacturer + ":");
            carList.forEach(car -> System.out.println(" -" + car));
        });
    }
}