/*
 * Program to calculate cube using Functional Interface (Lambda Expression)
 * */


import java.util.Scanner;

interface Cube
{
    int calculate(int n);
}

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Cube c = (n) -> n * n * n;

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Cube = " + c.calculate(num));
    }
}

