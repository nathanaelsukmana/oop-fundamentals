package testpackage.data;

public class Bus implements Car{
    public void drive() {
        System.out.println("Bus drive");
    }


    public int getTier() {
        return 8;
    }


    public String getBrand() {
        return "Mercedes Benz";
    }

    public boolean isMaintenance(){
        return false;
    }

    public boolean isBig(){
        return false;
    }
}
