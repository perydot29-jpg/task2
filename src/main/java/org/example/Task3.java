package org.example;

import java.util.ArrayList;

public class Task3 {
    public static void main(String[] args) {
        ArrayList<Employee> employees = new ArrayList<>();
        createList(employees);
        employees.stream().filter(x -> x.getAge() > 30).forEach(x -> System.out.println(x.toString()));
    }

    public static void createList(ArrayList<Employee> employees) {
        employees.add(new Employee("ASED", 42, "aaaaa", 235.4));
        employees.add(new Employee("Cris", 28, "bbbbb", 123.6));
        employees.add(new Employee("Asi", 30, "ccccc", 277.1));
        employees.add(new Employee("Mira", 39, "bbbbb", 843.21));
        employees.add(new Employee("Pery", 41, "ddddd", 211.64));
        employees.add(new Employee("Dori", 26, "aaaaa", 183.76));
    }
}
