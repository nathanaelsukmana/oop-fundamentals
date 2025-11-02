public class PersonApp {
    static void main() {

        //USE 1.CONSTRUCTOR
        var person1 = new Person("Jack","Bali");

        //USE 2.CONSTRUCTOR
        Person person2 = new Person("Fictor");

        //USE 3.CONSTRUCTOR
        Person person3;
        person3 = new Person();

        //System.out.println(person1); //when compiled, show unique id in memory position, exp: 8efb846
        //System.out.println(person2);
        //System.out.println(person3);

        //person1.name = "Jack"; (BEFORE WE HAVE CONSTRUCTOR)
        //person1.address= "Bali";
        //person1.country = "US"; --> ERROR because its Final

        System.out.println(person1.name);
        System.out.println(person1.address);
        System.out.println(person1.country);

        person1.greetings("Nathanael Sukmana");
        person3.greetings("Fictor"); //My Name is null (when dont have constructor) because we didnt set the value of the person3
    }
}
