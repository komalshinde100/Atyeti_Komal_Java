package Streams.EmployeQuestions;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;

public class SecondHighestSalary {
    static void main() {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Komal", "IT", 50000),
                new Employee(2, "Rahul", "HR", 40000),
                new Employee(3, "Sneha", "IT", 70000),
                new Employee(4, "Amit", "HR", 60000),
                new Employee(5, "Priya", "Finance", 80000)
        );

        double secondHighestSalary = employees.stream()
                .map(Employee::getSalary)
                .distinct()
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .orElseThrow(() ->
                        new RuntimeException("Salary not found"));

        System.out.println("Second Highest Salary: " + secondHighestSalary);
    }
    }

