 class Employee {
    String name;

    Employee(String name){
        this.name=name;
    }

    void sayHello(String name){
        System.out.println("Hi, " + name + "i am the Employee and my Name is" + this.name);
    }
}
