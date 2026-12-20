/*
 * Program to calculate square using Functional Interface (Lambda Expression)
 *
 * */


import java.util.Scanner;

interface Square
{
    int calculate(int n);
}

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Square s = (n) -> n * n;

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Square = " + s.calculate(num));
    }
}

