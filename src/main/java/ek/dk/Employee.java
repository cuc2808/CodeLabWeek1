package ek.dk;

import java.time.LocalDate;

public class Employee {
    String name;
    LocalDate birthDate;
    String department;
    double salary;

    public Employee(String name, LocalDate birthDate, String department, double salary) {
        this.name = name;
        this.birthDate = birthDate;
        this.department = department;
        this.salary = salary;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name='" + name + '\'' +
                ", birthDate=" + birthDate +
                ", department='" + department + '\'' +
                ", salary=" + salary +
                '}';
    }

    public String getName() {
        return name;
    }

    public LocalDate getBirthDate() {
        return birthDate;
    }

    public String getDepartment() {
        return department;
    }

    public double getSalary() {
        return salary;
    }
}
