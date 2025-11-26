import java.util.Arrays;
import java.util.Comparator;
import java.util.Scanner;

/**
 * Клас Plane описує літак з 5-ма характеристиками
 */
class Plane {
    private String model;   // Модель літака
    private int capacity;   // Кількість пасажирів
    private double range;   // Максимальна дальність польоту
    private int year;       // Рік випуску
    private double speed;   // Максимальна швидкість

    public Plane(String model, int capacity, double range, int year, double speed) {
        this.model = model;
        this.capacity = capacity;
        this.range = range;
        this.year = year;
        this.speed = speed;
    }

    public String getModel() {return model;}

    public int getCapacity() {return capacity;}

    public double getRange() {return range;}

    public int getYear() {return year;}

    public double getSpeed() {return speed;}

    /**
     * Порівнюємо літаки за всіма полями за допомогою equals
     */
    @Override
    public boolean equals(Object obj) {
        if (this == obj) return true; // порівнюємо сам обʼєкт
        if (!(obj instanceof Plane)) return false; // якщо інший тип
        Plane other = (Plane) obj;
        return model.equals(other.model)
                && capacity == other.capacity
                && Double.compare(range, other.range) == 0
                && year == other.year
                && Double.compare(speed, other.speed) == 0;
    }

    @Override
    public String toString() {
        return String.format("Plane{model='%s', capacity=%d, range=%.1f, year=%d, speed=%.1f}",
                model, capacity, range, year, speed);
    }
}

/**
 * Головний клас програми
 */
public class Main {
    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);

        // Ввод одного самолёта пользователем
        System.out.println("Введіть дані літака: ");
        System.out.print("Модель: ");
        String model = scanner.nextLine();
        System.out.print("Кількість пасажирів: ");
        int capacity = scanner.nextInt();
        System.out.print("Максимальна дальність польоту: ");
        double range = scanner.nextDouble();
        System.out.print("Рік випуску: ");
        int year = scanner.nextInt();
        System.out.print("Максимальна швидкість: ");
        double speed = scanner.nextDouble();

        Plane userPlane = new Plane(model, capacity, range, year, speed);

        // Массив самолётов
        Plane[] planes = {
                new Plane("Boeing 737", 215, 7000, 2017, 839),
                new Plane("Airbus A350", 350, 15000, 2010, 950),
                new Plane("Boeing 787-9 Dreamliner", 290, 14140, 2014, 902),
                new Plane("Embraer E195-E2", 146, 4815, 2019, 870),
                userPlane
        };

        // Сортування:
        // 1) по capacity (за зростанням)
        // 2) якщо capacity однаковый - по speed (за спаданням)
        Arrays.sort(planes,
                Comparator.comparingInt(Plane::getCapacity)
                        .thenComparing(Comparator.comparingDouble(Plane::getSpeed).reversed())
        );

        System.out.println("\nСортування за кількістю пасажирів та швидкості:");
        for (Plane p : planes) {
            System.out.println(p);
        }

        // Пошук літака
        scanner.nextLine();
        System.out.println("\nВведіть дані для пошука літака:");
        System.out.print("Модель: ");
        String searchModel = scanner.nextLine();
        System.out.print("Кількість пасажирів: ");
        int searchCapacity = scanner.nextInt();
        System.out.print("Дальність польоту: ");
        double searchRange = scanner.nextDouble();
        System.out.print("Рік випуску: ");
        int searchYear = scanner.nextInt();
        System.out.print("Швидкість: ");
        double searchSpeed = scanner.nextDouble();

        Plane target = new Plane(searchModel, searchCapacity, searchRange, searchYear, searchSpeed);

        boolean found = false;
        for (Plane p : planes) {
            if (p.equals(target)) {
                System.out.println("Літак знайдено: " + p);
                found = true;
                break;
            }
        }

        if (!found) {
            System.out.println("Літак не знайдено");
        }

        scanner.close();
    }
}
