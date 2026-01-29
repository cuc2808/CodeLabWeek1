package ek.dk;

import java.time.LocalDate;
import java.time.Month;
import java.time.Period;
import java.util.*;
import java.util.function.Consumer;
import java.util.function.Function;
import java.util.function.Predicate;
import java.util.stream.Collector;
import java.util.stream.Collectors;

//TIP To <b>Run</b> code, press <shortcut actionId="Run"/> or
// click the <icon src="AllIcons.Actions.Execute"/> icon in the gutter.
public class Main {

    public static Collection<Employee> employee = employees();

    public static void main(String[] args) {


        //Find highest Salary
        Optional<Employee> highestPay = employee.stream()
                .max(Comparator.comparingDouble(Employee::getSalary));
        System.out.println(highestPay);

        //Count the number of employees in each department
        Map<String, List<Employee>> groupByDepartment = employee.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment));
        groupByDepartment.forEach((dept, employeeList) -> System.out.println(dept + " : " + employeeList.size()));

        // Group and average salary
        Map<String, Double> groupByDepartment1 = employee.stream() //Look at collector :D
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
        System.out.println(groupByDepartment1);

        // Filter and display employees whose salary is above a certain threshold.
        List<Employee> salaryAboveList = employee.stream()
                .filter(employee1 -> employee1.getSalary() > 10)
                .toList();
        System.out.println(salaryAboveList);

        // Calculate the age of each employee based on their birthdate.
        employee.forEach((employee1 -> System.out.println(employee1.getName() + " : " +
                Period.between(employee1
                                .getBirthDate(), LocalDate.now())
                        .getYears())));

        // Calculate the average age of all employees.
        Double averageAge = employee.stream()
                .mapToInt(employee1 -> Period.between(employee1.getBirthDate(), LocalDate.now()).getYears())
                .average().getAsDouble();
        System.out.println(averageAge);

        //Find the three oldest employees
        List<Employee> top2 =
                employee.stream()
                        .sorted(Comparator.comparing(Employee::getBirthDate))
                        .limit(3)
                        .toList(); // Java 16+

        System.out.println(top2);

        System.out.println();

        // Filter and display employees who have birthdays in a specific month.
        List<Employee> specificMonth = employee.stream()
                .filter((employee1) -> employee1.getBirthDate().getMonthValue() == 1)
                .collect(Collectors.toList());
        System.out.println(specificMonth);
        System.out.println();

        // Group employees by birth month and display the count of employees in each group.
        Map<Month, List<Employee>> monthListMap = employee.stream()
                .collect(Collectors.groupingBy((employee1 -> employee1.getBirthDate().getMonth())));
        monthListMap.forEach((month, list) -> System.out.println(month + " : " + list.size()));

        //List all employees who has a birthday in the current month.
        List<Employee> currentMonth = employee.stream()
                .filter((employee1) -> employee1.getBirthDate().getMonthValue() == LocalDate.now().getMonthValue())
                .collect(Collectors.toList());
        System.out.println(specificMonth);
        System.out.println();

        //Create a method to sort employees based on different criteria, such as age, salary, or name.

    }

    //Create a method to sort employees based on different criteria, such as age, salary, or name.
    void sortEmployees(String sortingType) {
        Double averageAge;
        List<Employee> specificMonth;
        Map<String, Double> groupByDepartment;
        switch (sortingType.toUpperCase()) {
            case "SALARYAVG" -> {
                groupByDepartment = employee.stream() //Look at collector :D
                        .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.averagingDouble(Employee::getSalary)));
                System.out.println(groupByDepartment);
            }
            case "AGEAVG" -> {
                averageAge = employee.stream()
                        .mapToInt(employee1 -> Period.between(employee1.getBirthDate(), LocalDate.now()).getYears())
                        .average().getAsDouble();
                System.out.println(averageAge);
            }
            case "NAMES" -> {
                specificMonth = employee.stream()
                        .filter((employee1) -> employee1.getBirthDate().getMonthValue() == 1)
                        .collect(Collectors.toList());
                System.out.println(specificMonth);
            }
            default -> System.out.println("sorry bro");
        }
    }

    private static List<Employee> employees() {
        return List.of(
                new Employee("Christopher", LocalDate.of(2003,8,28), "Helsingør", 2.0),
                new Employee("Thomas", LocalDate.of(2002,6,27),"Lyngby", 55000.50),
                new Employee("Gabriel", LocalDate.of(2003,1,3), "Helsingør", 5000000.00),
                new Employee("Mundo", LocalDate.of(2023,1,3), "Helsingør", 5000000.00)
        );
    }
}