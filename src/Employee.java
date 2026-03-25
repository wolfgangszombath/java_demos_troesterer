public class Employee extends Person{
    private double salary;
    public static int nr_employees = 0;

    public Employee(String name, String givenname, int age, double salary) {
        super(name, givenname, age);
        this.salary = salary;
        Employee.nr_employees++;
    }

    public Employee(String name, String givenname, int age) {
        super(name, givenname, age);
        this.salary = 0;
        Employee.nr_employees++;
    }

    public double getSalary() {
        return salary;
    }

    public void setSalary(double salary) {
        this.salary = salary;
    }

    @Override
    public String toString() {
        return super.toString() + ',' + salary;
    }
}
