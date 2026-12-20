/*
 * Accept country names and display in descending order
 */


import java.util.Scanner;
import java.util.Arrays;
import java.util.Collections;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int n, i;

        System.out.print("Enter number of countries: ");
        n = sc.nextInt();

        String country[] = new String[n];

        System.out.println("Enter country names:");

        for(i = 0; i < n; i++)
        {
            country[i] = sc.next();
        }

        Arrays.sort(country, Collections.reverseOrder());

        System.out.println("Countries in descending order:");

        for(i = 0; i < n; i++)
        {
            System.out.println(country[i]);
        }
    }
}

