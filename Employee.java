class Employee {
    String name;
    double basicSalary;
    double bonus;
    double totalSalary;

    void input(String n, double b, double bo) {
        name = n;
        basicSalary = b;
        bonus = bo;
    }

    void calculateSalary() {
        totalSalary = basicSalary + bonus;
    }

    void display() {
        System.out.println("Employee Name: " + name);
        System.out.println("Total Salary: " + totalSalary);
    }

    public static void main(String[] args) {
        Employee e = new Employee();

        e.input("Rahul", 30000, 5000);
        e.calculateSalary();
        e.display();
    }
}