class Person {
String name;
String address;
final String country ="Indonesia"; //cant be changed bcs its final, we must set directly the value

    //METHOD
    void greetings(String name){
        System.out.println("Hello " + name + ", My Name is " + this.name);
    }


    //CONSTRUCTORS IS A FIRST METHOD THAT CALLED WHEN WE MAKE OBJECT
    //1.CONSTRUCTOR
    Person(String paramName, String paramAddress){
        name=paramName;
        address =paramAddress;
    }

    //CONSTRUCTOR OVERLOADING TO MAKE OPTIONS FOR MAKING OBJECTS
    //2. CONSTRUCTOR
    Person(String paramName){
        //call 1.constructor
        this(paramName,null);
    }

    //3. CONSTRUCTOR
    Person(){

    }

    //Variable Shadowing, counter: this keyword
    /*
    Person(String name, String address){
        name=name; //refer to parameter, not attributes from class
        address=address;
    }
     */

}
