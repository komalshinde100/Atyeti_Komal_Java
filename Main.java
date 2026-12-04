import Streams.EmployeQuestions.Employee;

import java.util.*;
import java.util.stream.*;

public class Main {
    public static void main(String[] args) {

        List<Employee> employees = Arrays.asList(
                new Employee(1, "Komal", "IT", 50000),
                new Employee(2, "Rahul", "HR", 40000),
                new Employee(3, "Sneha", "IT", 70000),
                new Employee(4, "Amit", "HR", 60000),
                new Employee(5, "Priya", "Finance", 80000)
        );
        System.out.println(employees);

    }
}