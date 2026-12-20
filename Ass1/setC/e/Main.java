/*
 *
 * Menu-driven program on 2D array
 *
 * */


import java.util.Scanner;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int a[][] = new int[10][10];
        int n, i, j, sum, choice;

        System.out.print("Enter size of matrix: ");
        n = sc.nextInt();

        System.out.println("Enter matrix elements:");

        for(i = 0; i < n; i++)
        {
            for(j = 0; j < n; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        do
        {
            System.out.println("\n1. Sum of diagonal elements");
            System.out.println("2. Sum of upper diagonal elements");
            System.out.println("3. Sum of lower diagonal elements");
            System.out.println("4. Exit");

            System.out.print("Enter choice: ");
            choice = sc.nextInt();

            sum = 0;

            switch(choice)
            {
                case 1:
                    for(i = 0; i < n; i++)
                    {
                        sum = sum + a[i][i];
                    }

                    System.out.println("Diagonal sum = " + sum);
                    break;

                case 2:
                    for(i = 0; i < n; i++)
                    {
                        for(j = i + 1; j < n; j++)
                        {
                            sum = sum + a[i][j];
                        }
                    }

                    System.out.println("Upper diagonal sum = " + sum);
                    break;

                case 3:
                    for(i = 0; i < n; i++)
                    {
                        for(j = 0; j < i; j++)
                        {
                            sum = sum + a[i][j];
                        }
                    }

                    System.out.println("Lower diagonal sum = " + sum);
                    break;

                case 4:
                    System.out.println("Exiting program...");
                    break;

                default:
                    System.out.println("Invalid choice");
            }

        } while(choice != 4);
    }
}
/*
 *
 * 
Enter size of matrix: 3
Enter matrix elements:
1 2 3
4 5 6
7 8 9

1. Sum of diagonal elements
2. Sum of upper diagonal elements
3. Sum of lower diagonal elements
4. Exit
Enter choice: 1
Diagonal sum = 15

1. Sum of diagonal elements
2. Sum of upper diagonal elements
3. Sum of lower diagonal elements
4. Exit
Enter choice: 2
Upper diagonal sum = 11

1. Sum of diagonal elements
2. Sum of upper diagonal elements
3. Sum of lower diagonal elements
4. Exit
Enter choice: 3
Lower diagonal sum = 19

1. Sum of diagonal elements
2. Sum of upper diagonal elements
3. Sum of lower diagonal elements
4. Exit
Enter choice: 4
Exiting program...

 *
 * */
