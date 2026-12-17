// пример полиморфизма на фигурах

// родительский класс
class Shape {
    double area() {
        return 0;
    }
}

// квадрат считает площадь по-своему
class Square extends Shape {
    double side = 4;

    @Override
    double area() {
        return side * side;
    }
}

// прямоугольник тоже по-своему
class Rectangle extends Shape {
    double width = 3;
    double height = 5;

    @Override
    double area() {
        return width * height;
    }
}

// тут забыли написать area()
class Triangle extends Shape {
}

public class Polymorphism {
    public static void main(String[] args) {
        Shape[] shapes = { new Square(), new Rectangle(), new Triangle() };

        // вызываем один и тот же метод, а считается по-разному
        for (Shape shape : shapes) {
            System.out.println("площадь: " + shape.area());
        }

        // вывод: польза в том, что один цикл работает со всеми фигурами,
        // и для новой фигуры его не надо менять.
        // минус в том, что не сразу видно, какой именно метод вызовется,
        // и ошибку легко пропустить (у треугольника получился 0).
        // по-моему пользы больше, а ошибку можно исправить,
        // если сделать Shape абстрактным классом
    }
}
