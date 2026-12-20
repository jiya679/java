/*
 * Display System Date and Time in Various Formats
 */


import java.util.Date;
import java.text.SimpleDateFormat;
import java.util.Calendar;

public class Main
{
    public static void main(String args[])
    {
        Date d = new Date();

        SimpleDateFormat f1 = new SimpleDateFormat("dd/MM/yyyy");
        SimpleDateFormat f2 = new SimpleDateFormat("MM-dd-yyyy");
        SimpleDateFormat f3 = new SimpleDateFormat("EEEE MMMM dd yyyy");
        SimpleDateFormat f4 = new SimpleDateFormat("E MMMM dd HH:mm:ss z yyyy");
        SimpleDateFormat f5 = new SimpleDateFormat("dd/MM/yy HH:mm:ss a Z");
        SimpleDateFormat f6 = new SimpleDateFormat("HH:mm:ss");

        Calendar c = Calendar.getInstance();

        System.out.println("Current date is: " + f1.format(d));
        System.out.println("Current date is: " + f2.format(d));
        System.out.println("Current date is: " + f3.format(d));
        System.out.println("Current date and time is " + f4.format(d));
        System.out.println("Current date and time is: " + f5.format(d));
        System.out.println("Current time is " + f6.format(d));

        System.out.println("Current week of year is: " +
        c.get(Calendar.WEEK_OF_YEAR));

        System.out.println("Current week of month: " +
        c.get(Calendar.WEEK_OF_MONTH));

        System.out.println("Current day of the year is: " +
        c.get(Calendar.DAY_OF_YEAR));
    }
}

