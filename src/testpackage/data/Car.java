package testpackage.data;


//Interface is like abstract class but all method will automatic abstract
//Child from car must declaration what inside HasBrand
public interface Car extends HasBrand, isMaintenance{

    void drive();
    int getTier();

    default boolean isBig(){
        return false;
    }
}
