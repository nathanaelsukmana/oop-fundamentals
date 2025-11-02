package testpackage.application;

//import is a must, BUT only public class that can be imported
//import testpackage.data.Product;

import testpackage.data.*; //this will import all classes inside data package

public class Application {
    public static void main(String[] args){

        //this works because Product Constructor is public not a no modifier/default
        Product product = new Product("Vivobook",600);

    }
}
