package testpackage.application;

public class EqualsApp {
    public static void main(String[] args){
        String first = "Nathan";
        first = first + "ael";

        System.out.println(first);

        String second = "Nathanael";
        System.out.println(second);

        System.out.println(first==second);
        //TRUE because .equals assess the value
        System.out.println(first.equals(second));

        String third = "Nathanael";

        //TRUE because the memory of the string is same even though the object is diff
        System.out.println(second==third);
        System.out.println(second.equals(third));
    }
}
