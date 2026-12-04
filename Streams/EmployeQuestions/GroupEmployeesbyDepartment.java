package Streams.EmployeQuestions;

import java.util.Arrays;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class GroupEmployeesbyDepartment {
    static void main() {
        List<Employee> employees = Arrays.asList(
                new Employee(1, "Komal", "IT", 50000),
                new Employee(2, "Rahul", "HR", 40000),
                new Employee(3, "Sneha", "IT", 70000),
                new Employee(4, "Amit", "HR", 60000),
                new Employee(5, "Priya", "Finance", 80000)
        );

        Map<String, List<Employee>> result = employees.stream()
                .collect(Collectors.groupingBy(
                        Employee::getDepartment
                ));

        result.forEach((department, employeeList) -> {
            System.out.println(department + " : " +
                    employeeList.stream()
                            .map(Employee::getName)
                            .collect(Collectors.toList()));
        });
    }
    }

