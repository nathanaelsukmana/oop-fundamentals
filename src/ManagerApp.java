public class ManagerApp {
    public static void main(String[] args){
        var manager = new Manager("Otto");
        manager.sayHello("Elon");

        var vp = new VicePresident("Elon");
        vp.sayHello("Otto");

        System.out.println(manager);
        System.out.println(vp);
    }
}
