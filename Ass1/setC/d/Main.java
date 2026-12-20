/*
 *
 * Count even and odd numbers in an array
 *
 * */


import java.util.Scanner;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n, i, even = 0, odd = 0;
        int a[] = new int[100];

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        System.out.println("Enter array elements:");

        for(i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        for(i = 0; i < n; i++)
        {
            if(a[i] % 2 == 0)
                even++;
            else
                odd++;
        }

        System.out.println("Even numbers = " + even);
        System.out.println("Odd numbers = " + odd);
    }
}

