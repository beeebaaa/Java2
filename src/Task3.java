import java.util.*;

public class Task3 {
    public static void main(String[] args) {

        //создаем HashSet и добавляем машины
        Set<Car> carSet = new HashSet<>();

        carSet.add(new Car("VIN123", "Camry", "Toyota", 2020, 15000, 25000));
        carSet.add(new Car("VIN456", "X5", "BMW", 2022, 5000, 45000));
        carSet.add(new Car("VIN123", "Corolla", "Toyota", 2021, 20000, 20000)); //дубликат по VIN

        System.out.println("Размер Set: " + carSet.size());

        //сортируем по году (от новых к старым)
        List<Car> carList = new ArrayList<>(carSet);
        Collections.sort(carList);

        System.out.println("\nМашины, отсортированные по году: ");
        for (Car car : carList) {
            System.out.println(car);
        }
    }
}

//создаем класс Car
class Car implements Comparable<Car> {
    private String vin;
    private String model;
    private String manufacturer;
    private int year;
    private int mileage;
    private double price;

    //конструктор
    public Car(String vin, String model, String manufacturer,
               int year, int mileage, double price) {
        this.vin = vin;
        this.model = model;
        this.manufacturer = manufacturer;
        this.year = year;
        this.mileage = mileage;
        this.price = price;
    }

    //переопределяем equals и hashCode
    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Car car = (Car) o;
        return Objects.equals(vin, car.vin);
    }

    @Override
    public int hashCode() {
        return Objects.hash(vin);
    }

    //реализуем Comparable
    @Override
    public int compareTo(Car other) {

        //от новых к старым (обратный порядок)
        return Integer.compare(other.year, this.year);
    }

    //геттеры для Stream API
    public String getVin() { return vin; }
    public String getModel() { return model; }
    public String getManufacturer() { return manufacturer; }
    public int getYear() { return year; }
    public int getMileage() { return mileage; }
    public double getPrice() { return price; }

    @Override
    public String toString() {
        return String.format("%s %s (%d) - пробег: %d км, цена: %.0f",
                manufacturer, model, year, mileage, price);
    }
}