
public class Employee {
    private String name;
    private int salary;

    public Employee(String name, int salary) {
        this.name = name;
        this.salary = salary;
    }

    public String getName() {
        return name;
    }


    public int getSalary() {
        return salary;
    }




    public void work() {

        System.out.println("Сотрудник " + getName() + " работает за " + getSalary() + "рублей" + " в месяц");
    }

    static class Manager extends Employee {
        public Manager(String name, int salary) {
            super(name, salary);
        }

        @Override
        public void work() {
            System.out.println("Менеджер " + getName() + " управляет за " +getSalary() + " рублей" + " в месяц");
        }
    }

    static class Developer extends Employee {
        public Developer(String name, int salary) {
            super(name, salary);
        }

        @Override
        public void work() {
            System.out.println("Разработчик " + getName() + " пишет код за " +getSalary() + " рублей" + " в месяц");
        }
    }
}

