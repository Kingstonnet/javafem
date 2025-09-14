package inheritance;

public class Cat extends Animal{

    @Override
    public void makesound() {
        System.out.println("meaw");
    }

    public void scratch(){
        System.out.println("i can scratch");
    }
}
