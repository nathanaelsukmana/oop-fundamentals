package testpackage.application;

import testpackage.data.City;
import testpackage.data.Location;

public class LocationApp {
    public static void main(String[] args) {

        //var location = new Location(); ERROR because Location is abstract class
        var city = new City();
        city.name = "Aachen";

        System.out.println(city.name);
    }
}
