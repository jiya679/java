/*
 *
 * Multilevel inheritance – Person, Employee, Manager
 *
 * */

import java.util.Scanner;

class Person
{
    String name;
    int age;
}

class Employee extends Person
{
    int emp_id;
    double salary;
}

class Manager extends Employee
{
    String department;
}

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Manager m = new Manager();

        System.out.print("Enter name: ");
        m.name = sc.nextLine();

        System.out.print("Enter age: ");
        m.age = sc.nextInt();

        System.out.print("Enter employee id: ");
        m.emp_id = sc.nextInt();

        System.out.print("Enter salary: ");
        m.salary = sc.nextDouble();

        sc.nextLine();

        System.out.print("Enter department: ");
        m.department = sc.nextLine();

        System.out.println("\nManager Details:");
        System.out.println("Name: " + m.name);
        System.out.println("Age: " + m.age);
        System.out.println("Employee ID: " + m.emp_id);
        System.out.println("Salary: " + m.salary);
        System.out.println("Department: " + m.department);
    }
}
