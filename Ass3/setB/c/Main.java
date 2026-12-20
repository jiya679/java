/*
 * Interface Salary – Calculate Net Salary
 * */

import java.util.Scanner;

interface Salary
{
    void acceptDetails();
    void calculateSalary();
}

class Employee implements Salary
{
    int emp_id;
    String emp_name;
    double basic_salary;
    double net_salary;

    Scanner sc = new Scanner(System.in);

    public void acceptDetails()
    {
        System.out.print("Enter Employee ID: ");
        emp_id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Employee Name: ");
        emp_name = sc.nextLine();

        System.out.print("Enter Basic Salary: ");
        basic_salary = sc.nextDouble();
    }

    public void calculateSalary()
    {
        double hra = basic_salary * 20 / 100;
        double da = basic_salary * 10 / 100;

        net_salary = basic_salary + hra + da;
    }

    void display()
    {
        System.out.println("\nEmployee ID: " + emp_id);
        System.out.println("Employee Name: " + emp_name);
        System.out.println("Basic Salary: " + basic_salary);
        System.out.println("Net Salary: " + net_salary);
    }
}

public class Main
{
    public static void main(String args[])
    {
        Employee e = new Employee();

        e.acceptDetails();
        e.calculateSalary();
        e.display();
    }
}
