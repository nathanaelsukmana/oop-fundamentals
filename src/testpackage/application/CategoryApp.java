package testpackage.application;

import testpackage.data.Category;

public class CategoryApp {
    public static void main(String[] args){
        var category = new Category();
        category.setId("ID");
        category.id = null;

        System.out.println(category.getId());
    }
}
