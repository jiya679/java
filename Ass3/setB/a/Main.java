/*
 * Abstract class Order – Purchase Order and Sales Order
 *
 * */

import java.util.Scanner;

abstract class Order
{
    int id;
    String description;

    abstract void accept();
    abstract void display();
}

class PurchaseOrder extends Order
{
    String customer_name;
    Scanner sc = new Scanner(System.in);

    void accept()
    {
        System.out.print("Enter Order ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Description: ");
        description = sc.nextLine();

        System.out.print("Enter Customer Name: ");
        customer_name = sc.nextLine();
    }

    void display()
    {
        System.out.println("Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Customer Name: " + customer_name);
    }
}

class SalesOrder extends Order
{
    String vendor_name;
    Scanner sc = new Scanner(System.in);

    void accept()
    {
        System.out.print("Enter Order ID: ");
        id = sc.nextInt();
        sc.nextLine();

        System.out.print("Enter Description: ");
        description = sc.nextLine();

        System.out.print("Enter Vendor Name: ");
        vendor_name = sc.nextLine();
    }

    void display()
    {
        System.out.println("Order ID: " + id);
        System.out.println("Description: " + description);
        System.out.println("Vendor Name: " + vendor_name);
    }
}

public class Main
{
    public static void main(String args[])
    {
        PurchaseOrder p[] = new PurchaseOrder[3];
        SalesOrder s[] = new SalesOrder[3];

        System.out.println("Enter Purchase Order Details:");

        for(int i = 0; i < 3; i++)
        {
            p[i] = new PurchaseOrder();
            p[i].accept();
        }

        System.out.println("\nEnter Sales Order Details:");

        for(int i = 0; i < 3; i++)
        {
            s[i] = new SalesOrder();
            s[i].accept();
        }

        System.out.println("\nPurchase Order Details:");

        for(int i = 0; i < 3; i++)
        {
            p[i].display();
        }

        System.out.println("\nSales Order Details:");

        for(int i = 0; i < 3; i++)
        {
            s[i].display();
        }
    }
}
