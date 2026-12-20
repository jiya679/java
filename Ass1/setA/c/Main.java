/*
Menu-driven operations
*/

import java.util.Scanner;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int choice, n, i, fact, num, rem, sum, temp;
        double r, h, volume;

        do
        {
            System.out.println("\n1. Volume of Cylinder");
            System.out.println("2. Factorial");
            System.out.println("3. Armstrong Number");
            System.out.println("4. Exit");

            System.out.print("Enter your choice: ");
            choice = sc.nextInt();

            switch(choice)
            {
                case 1:
                    System.out.print("Enter radius: ");
                    r = sc.nextDouble();

                    System.out.print("Enter height: ");
                    h = sc.nextDouble();

                    volume = 3.14 * r * r * h;

                    System.out.println("Volume = " + volume);
                    break;

                case 2:
                    System.out.print("Enter a number: ");
                    n = sc.nextInt();

                    fact = 1;

                    for(i = 1; i <= n; i++)
                    {
                        fact = fact * i;
                    }

                    System.out.println("Factorial = " + fact);
                    break;

                case 3:
                    System.out.print("Enter a number: ");
                    num = sc.nextInt();

                    temp = num;
                    sum = 0;

                    while(num > 0)
                    {
                        rem = num % 10;
                        sum = sum + (rem * rem * rem);
                        num = num / 10;
                    }

                    if(sum == temp)
                        System.out.println("Armstrong Number");
                    else
                        System.out.println("Not an Armstrong Number");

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

