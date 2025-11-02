package testpackage.data;

public class M4 implements Car{

    public void drive() {
        System.out.println("M4 drive");
    }


    public int getTier() {
        return 4;
    }

    public String getBrand(){
        return "BMW";
    }

    public boolean isMaintenance(){
        return false;
    }
}
