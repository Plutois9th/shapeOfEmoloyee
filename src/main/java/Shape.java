public abstract class Shape {

    public abstract void draw();
}
class Circle extends Shape {
    @Override
    public void draw() {
        System.out.println("Нарисовать круг.");
    }
}
class Rectangle extends Shape {
    @Override
    public void draw() {
        System.out.println("Нарисовать прямоугольник.");
    }
}
