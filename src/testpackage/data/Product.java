//PACKAGE

package testpackage.data;

import java.util.Objects;

public class Product {

    //accessible only in package data
    protected String name;
    protected int price;

    public Product(String name, int price){
        this.name=name;
        this.price=price;
    }

    //one of the override method
    public String toString(){
        return "Product name: " + name + ", price: " + price;
    }

    /* MANUAL
    public boolean equals(Object obj) {
        if(obj == this){
            return true;
        }

        if(!(obj instanceof Product)){
            return false;
        }

        Product product = (Product) obj{
            return false;
        }

        if(this.name == null){
            return this.name.equals(product.name);
        } else {
            return product.name == null;
        }
    }
     */

    //equals() auto
    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;

        Product product = (Product) o;
        return price == product.price && Objects.equals(name, product.name);
    }

    @Override
    public int hashCode() {
        int result = Objects.hashCode(name);
        result = 31 * result + price;
        return result;
    }
}
