package testpackage.data;

public class Category {
    public String id;
    private boolean expensive;

    //Setter and Getter automatic: Code -> Generate/Command + N -> Setter and Getter
    public String getId() {
        return id;
    }

    public void setId(String id) {
        //Setter validation
        if (id != null){
            this.id = id;
        }

    }

    public boolean isExpensive() {
        return expensive;
    }

    public void setExpensive(boolean expensive) {
        this.expensive = expensive;
    }
}
