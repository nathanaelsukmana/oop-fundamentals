package testpackage.application;

import testpackage.data.Car;
import testpackage.data.M4;

//ideal is make contract with interface not abstract
public class CarAPP{
    public static void main(String[] args) {
        Car car = new M4();
        System.out.println(car.getTier());
        car.drive();

    }
}
