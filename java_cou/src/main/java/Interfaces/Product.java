package Interfaces;

public interface Product {
     String getName();
     void SetName(String name);
    default double getPrice(){
        return 50;
    }
    default void setPrice(double price){

    }

}
