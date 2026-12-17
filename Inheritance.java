// пример пользы и вреда наследования на птицах

// родительский класс
class Bird {
    String name;

    Bird(String name) {
        this.name = name;
    }

    void eat() {
        System.out.println(name + " ест");
    }

    void fly() {
        System.out.println(name + " летит");
    }
}

// польза: воробью не нужно заново писать eat() и fly(),
// всё это он получает от родителя
class Sparrow extends Bird {
    Sparrow(String name) {
        super(name);
    }
}

// вред: пингвин тоже птица, но летать не умеет,
// а метод fly() всё равно ему достался
class Penguin extends Bird {
    Penguin(String name) {
        super(name);
    }

    // приходится переопределять метод и выкидывать ошибку
    @Override
    void fly() {
        throw new UnsupportedOperationException(name + " не умеет летать");
    }
}

public class Inheritance {
    public static void main(String[] args) {
        Bird[] birds = { new Sparrow("воробей"), new Penguin("пингвин") };

        for (Bird bird : birds) {
            bird.eat(); // работает у всех

            // мы думаем, что любая птица летает, но на пингвине будет ошибка
            try {
                bird.fly();
            } catch (UnsupportedOperationException e) {
                System.out.println("ошибка: " + e.getMessage());
            }
        }

        // вывод: наследование убирает повторы в коде,
        // но если родитель умеет то, чего не умеет наследник, будут проблемы.
        // лучше вынести полёт в отдельный интерфейс
    }
}
