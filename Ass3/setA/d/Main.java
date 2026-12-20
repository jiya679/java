/*
 * Interface Operation – Area and Volume of Cylinder
 *
 * */

import java.util.Scanner;

interface Operation
{
    double PI = 3.142;

    void area();
    void volume();
}

class Cylinder implements Operation
{
    double radius, height;

    Cylinder(double r, double h)
    {
        radius = r;
        height = h;
    }

    public void area()
    {
        double a = 2 * PI * radius * (radius + height);
        System.out.println("Area = " + a);
    }

    public void volume()
    {
        double v = PI * radius * radius * height;
        System.out.println("Volume = " + v);
    }
}

public class Main
{
    public static void main(String args[])
    {
        Scanner sc = new Scanner(System.in);

        System.out.print("Enter radius: ");
        double r = sc.nextDouble();

        System.out.print("Enter height: ");
        double h = sc.nextDouble();

        Cylinder c = new Cylinder(r, h);

        c.area();
        c.volume();
    }
}
