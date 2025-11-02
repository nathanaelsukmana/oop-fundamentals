class Parent {
String name;
void doIt(){
    System.out.println("Do it in Parent");
}
}

class Child extends Parent{
String name; //Variable Hiding
void doIt(){
    System.out.println("Do it in Child");
    System.out.println("Parent name: " + name);
}
}
