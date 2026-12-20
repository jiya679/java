/*
 *
 * Cube using Function Interface (Lambda Expression)
 *
 * */

import java.util.Scanner;
import java.util.function.Function;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        Function<Integer, Integer> f = (n) -> n * n * n;

        System.out.print("Enter a number: ");
        int num = sc.nextInt();

        System.out.println("Cube = " + f.apply(num));
    }
}
