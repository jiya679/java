/*
 *
 * Abstract class Staff and subclass OfficeStaff
 *
 * */

import java.util.Scanner;

abstract class Staff
{
    protected int id;
    protected String name;

    Staff(int id, String name)
    {
        this.id = id;
        this.name = name;
    }
}

class OfficeStaff extends Staff
{
    String department;

    OfficeStaff(int id, String name, String department)
    {
        super(id, name);
        this.department = department;
    }

    void display()
    {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
    }
}

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter number of staff: ");
        int n = sc.nextInt();

        OfficeStaff obj[] = new OfficeStaff[n];

        for(int i = 0; i < n; i++)
        {
            sc.nextLine();

            System.out.print("Enter ID: ");
            int id = sc.nextInt();

            sc.nextLine();

            System.out.print("Enter Name: ");
            String name = sc.nextLine();

            System.out.print("Enter Department: ");
            String dept = sc.nextLine();

            obj[i] = new OfficeStaff(id, name, dept);
        }

        System.out.println("\nStaff Details:");

        for(int i = 0; i < n; i++)
        {
            obj[i].display();
        }
    }
}
