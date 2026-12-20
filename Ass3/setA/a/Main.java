/*
 *
 * Multilevel inheritance – Continent, Country, State
 * Remember: Continent → Country → State is multilevel inheritance.
 * */

class Continent
{
    String continent = "Asia";
}

class Country extends Continent
{
    String country = "India";
}

class State extends Country
{
    String state = "Maharashtra";
}

public class Main
{
    public static void main(String args[])
    {
        State s = new State();

        System.out.println("Continent: " + s.continent);
        System.out.println("Country: " + s.country);
        System.out.println("State: " + s.state);
        System.out.println("Place: Pune");
    }
}
