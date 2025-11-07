
public class Main {
    public static void main(String[] args) {
        Employee.Manager manager = new Employee.Manager("Григорий", 70000);
        Employee.Developer dev = new Employee.Developer("Игорь", 160000);

        manager.work();
        dev.work();


        Shape circle = new Circle();
        Shape rectangle = new Rectangle();

        circle.draw();
        rectangle.draw();

    }
}