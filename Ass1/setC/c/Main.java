/*
 *
 * Find largest and smallest element in an array
 *
 * */


import java.util.Scanner;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n, i;
        int a[] = new int[100];

        System.out.print("Enter number of elements: ");
        n = sc.nextInt();

        System.out.println("Enter array elements:");

        for(i = 0; i < n; i++)
        {
            a[i] = sc.nextInt();
        }

        int max = a[0];
        int min = a[0];

        for(i = 0; i < n; i++)
        {
            if(a[i] > max)
                max = a[i];

            if(a[i] < min)
                min = a[i];
        }

        System.out.println("Largest element = " + max);
        System.out.println("Smallest element = " + min);
    }
}

