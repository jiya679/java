/*
 * Display multiplication tables from 1 to 15
 * */


public class Main
{
    public static void main(String args[])
    {
        int i, j;

        for(i = 1; i <= 15; i++)
        {
            System.out.println("\nTable of " + i);

            for(j = 1; j <= 10; j++)
            {
                System.out.println(i + " * " + j + " = " + (i * j));
            }
        }
    }
}

