// пример композиции и агрегации на машине

class Engine {
    void start() {
        System.out.println("двигатель запущен");
    }
}

class Driver {
    String name;

    Driver(String name) {
        this.name = name;
    }
}

class Car {
    // композиция: двигатель создаётся внутри машины
    // и без машины не существует
    private Engine engine = new Engine();

    // агрегация: водитель приходит снаружи
    // и может существовать сам по себе
    private Driver driver;

    // водителя передаём в метод, он не создаётся внутри
    void setDriver(Driver driver) {
        this.driver = driver;
    }

    void drive() {
        engine.start();
        if (driver != null) {
            System.out.println("за рулём " + driver.name);
        } else {
            System.out.println("в машине нет водителя");
        }
    }
}

public class CompositionAggregation {
    public static void main(String[] args) {
        // водитель создан отдельно от машины
        Driver ivan = new Driver("иван");

        Car car1 = new Car();
        car1.setDriver(ivan);
        car1.drive();

        // этот же водитель может сесть в другую машину
        Car car2 = new Car();
        car2.setDriver(ivan);
        car2.drive();

        // если удалить машину, водитель останется (агрегация),
        // а двигатель пропадёт вместе с ней (композиция)
        car1 = null;
        System.out.println("водитель остался: " + ivan.name);

        // отличие: в композиции часть не живёт без целого,
        // в агрегации часть можно использовать отдельно
    }
}
