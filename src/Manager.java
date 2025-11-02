 class Manager extends Employee {
     String company;

     void sayHello(String name) {
         System.out.println("Hi " + name + ",my Name is " + this.name);
     }

     Manager(String name) {
         super(name);
     }

     Manager(String name, String company) {
         super(name);
         this.company = company;

     }
 }
