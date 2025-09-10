import java.util.ArrayList;
import java.util.List;
import java.util.stream.Collectors;

public class Main {
    public static void main(String[] args) {
        // Создание списка автомобилей
        List<Car> cars = new ArrayList<>();
        cars.add(new Car("a123me", "Mercedes", "White", 0, 8_300_000));
        cars.add(new Car("b873of", "Volga", "Black", 0, 673_000));
        cars.add(new Car("w487mn", "Lexus", "Grey", 76_000, 900_000));
        cars.add(new Car("p987hj", "Volga", "Red", 610, 704_340));
        cars.add(new Car("c987ss", "Toyota", "White", 254_000, 761_000));
        cars.add(new Car("o983op", "Toyota", "Black", 698_000, 740_000));
        cars.add(new Car("p146op", "BMW", "White", 271_000, 850_000));
        cars.add(new Car("u893ii", "Toyota", "Purple", 210_900, 440_000));
        cars.add(new Car("l097df", "Toyota", "Black", 108_000, 780_000));
        cars.add(new Car("y876wd", "Toyota", "Black", 160_000, 1_000_000));

        // Вывод списка автомобилей
        System.out.println("Автомобили в базе:");
        System.out.println("Number\tModel\tColor\tMileage\tCost");
        cars.forEach(System.out::println);

        // Задание 1: Номера автомобилей по цвету или пробегу
        String colorToFind = "Black";
        long mileageToFind = 0L;
        System.out.print("\nНомера автомобилей по цвету или пробегу: ");
        String result1 = cars.stream()
                .filter(car -> car.getColor().equals(colorToFind) || car.getMileage() == mileageToFind)
                .map(Car::getNumber)
                .collect(Collectors.joining(" "));
        System.out.println(result1);

        // Задание 2: Количество уникальных моделей в ценовом диапазоне
        long minPrice = 700_000L;
        long maxPrice = 800_000L;
        long uniqueModelsCount = cars.stream()
                .filter(car -> car.getCost() >= minPrice && car.getCost() <= maxPrice)
                .map(Car::getModel)
                .distinct()
                .count();
        System.out.println("Уникальные автомобили: " + uniqueModelsCount + " шт.");

        // Задание 3: Цвет автомобиля с минимальной стоимостью
        String minCostColor = cars.stream()
                .reduce((car1, car2) -> car1.getCost() < car2.getCost() ? car1 : car2)
                .map(Car::getColor)
                .orElse("Нет данных");
        System.out.println("Цвет автомобиля с минимальной стоимостью: " + minCostColor);

        // Задание 4: Средняя стоимость искомой модели
        String modelToFind1 = "Toyota";
        String modelToFind2 = "Volvo";
        double avgCost1 = cars.stream()
                .filter(car -> car.getModel().equals(modelToFind1))
                .mapToLong(Car::getCost)
                .average()
                .orElse(0);
        double avgCost2 = cars.stream()
                .filter(car -> car.getModel().equals(modelToFind2))
                .mapToLong(Car::getCost)
                .average()
                .orElse(0);
        System.out.printf("Средняя стоимость модели %s: %.2f%n", modelToFind1, avgCost1);
        System.out.printf("Средняя стоимость модели %s: %.2f%n", modelToFind2, avgCost2);
    }
}
