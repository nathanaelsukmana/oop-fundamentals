package testpackage.application;

import testpackage.data.Animal;
import testpackage.data.Cat;

public class AnimalApp {
    public static void main(String[] args){
        Animal animal = new Cat();
        animal.name = "Chiko";
        animal.run();
    }
}
