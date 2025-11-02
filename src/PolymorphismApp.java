import java.nio.file.DirectoryNotEmptyException;

public class PolymorphismApp {
    // one form can be another form || if poly wanna works, i should make the method in parentsclass
    // VicePresident vp = new VicePresident("Dino");
    public static void main(String[] args){
        Employee employee = new Manager("Pieters");
        employee.sayHello("Yusuf");

        employee = new Manager("Yusuf");
        employee.sayHello("Dino");

        employee = new VicePresident("Dino");
        employee.sayHello("Yusuf");

        sayHello(new Employee("Nathan"));
        sayHello(new Manager("Shelli"));
        sayHello(new VicePresident("Nisa"));

    }


    static void sayHello(Employee employee) {
        //type check = instanceof and casts
        if(employee instanceof VicePresident){
            VicePresident vicePresident = (VicePresident) employee;
            System.out.println("Hello VP, " + vicePresident.name);
        } else if(employee instanceof Manager){
            Manager manager = (Manager) employee;
            System.out.println("Hello Manager, " + manager.name);
        } else{
            System.out.println("Hello Employee, " + employee.name);
        }

    }
}

