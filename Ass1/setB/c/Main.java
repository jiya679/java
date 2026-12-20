/*
 * Menu-driven operations
 */


import java.util.Scanner;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int choice, n;

        do
        {
            System.out.println("\n1. Find Square");
            System.out.println("2. Find Cube");
            System.out.println("3. Positive or Negative");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter a number: ");
                    n = sc.nextInt();

                    System.out.println("Square = " + (n * n));
                    break;

                case 2:
                    System.out.print("Enter a number: ");
                    n = sc.nextInt();

                    System.out.println("Cube = " + (n * n * n));
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    n = sc.nextInt();

                    if(n > 0)
                        System.out.println("Positive Number");
                    else if(n < 0)
                        System.out.println("Negative Number");
                    else
                        System.out.println("Zero");

                    break;

                case 4:
                    System.out.println("Exiting Program...");
                    break;

                default:
                    System.out.println("Invalid Choice");
            }

        } while(choice != 4);
    }
}

