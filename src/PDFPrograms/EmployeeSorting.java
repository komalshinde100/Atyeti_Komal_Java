package PDFPrograms;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;

 class Employee {
    int id;
    String name;
    double salary;

    Employee (int id, String name, double salary){
        this.id =id;
        this.name = name;
        this.salary = salary;
    }
    public String toString() {
        return id + " " + name + " " + salary;
    }
}

    public class EmployeeSorting{
        static void main() {

            ArrayList<Employee> employees = new ArrayList<>();

            employees.add(new Employee(1, "Komal", 30000));
            employees.add(new Employee(2, "Rahul", 45000));
            employees.add(new Employee(3, "Amit", 25000));
            employees.add(new Employee(4, "Priya", 35000));

            // Sort by salary (ascending)
            Collections.sort(employees,
                    Comparator.comparingDouble(e -> e.salary));

            System.out.println("Sorting by Salary:");

            for (Employee e : employees) {
                System.out.println(e);
            }

            // Sort by name (alphabetical)
            Collections.sort(employees,
                    Comparator.comparing(e -> e.name));

            System.out.println("Sorting by Name:");

            for (Employee e : employees) {
                System.out.println(e);
            }
        }
    }
