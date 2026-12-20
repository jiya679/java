// Transpose of Matrix
import java.util.Scanner;

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        int a[][] = new int[10][10];
        int r, c, i, j;

        System.out.print("Enter rows: ");
        r = sc.nextInt();

        System.out.print("Enter columns: ");
        c = sc.nextInt();

        System.out.println("Enter matrix elements row-wise:");

        for(i = 0; i < r; i++)
        {
            System.out.print("Enter row " + (i + 1) + ": ");

            for(j = 0; j < c; j++)
            {
                a[i][j] = sc.nextInt();
            }
        }

        System.out.println("\nOriginal Matrix:");

        for(i = 0; i < r; i++)
        {
            for(j = 0; j < c; j++)
            {
                System.out.print(a[i][j] + "\t");
            }
            System.out.println();
        }

        System.out.println("\nTranspose of Matrix:");

        for(i = 0; i < c; i++)
        {
            for(j = 0; j < r; j++)
            {
                System.out.print(a[j][i] + "\t");
            }
            System.out.println();
        }
    }
}
/*

──(jiya㉿jiya)-[~/Core Java/Ass1/setB/b]
└─$ java Main      
Enter rows: 4
Enter columns: 4
Enter matrix elements row-wise:
Enter row 1: 1 2 3 4
Enter row 2: 5 6 7 8  
Enter row 3: 9 10 11 12
Enter row 4: 13 14 15 16

Original Matrix:
1	2	3	4	
5	6	7	8	
9	10	11	12	
13	14	15	16	

Transpose of Matrix:
1	5	9	13	
2	6	10	14	
3	7	11	15	
4	8	12	16
*/
