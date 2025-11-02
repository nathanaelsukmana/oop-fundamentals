//Inheritance = extends, so VP have all attributes from Manager, dont need copy paste
public class VicePresident extends Manager{

    //Method Overriding
    void sayHello (String name){
        System.out.println("Hi " + name + ",im the VP and my Name is " + this.name);
    }

    VicePresident(String name){
        //There is 2 Constructor, but its OK if only want to use 1 Constructor
        super(name);
    }
}
