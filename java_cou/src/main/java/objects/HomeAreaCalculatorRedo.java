package objects;

import java.util.Scanner;

public class HomeAreaCalculatorRedo {

    private Scanner scanner=new Scanner(System.in);
    public static void main(String[] args) {

        var r=new Rectangle();
        var h=new HomeAreaCalculatorRedo();
        r.setLength(50);
        r.setWidth(25);
        double areaofr=r.calculateArea();

        var r1=new Rectangle(50,25);

        double areaofr1=h.calculateAreaofRomm(r1);

        System.out.println(areaofr);
        System.out.println(areaofr1);

        PersonRecord p=new PersonRecord(1,"king");
        System.out.println(p.firstName());
    }

    public Rectangle getRoom(){
        System.out.println("enter the length of the room");
        double length=scanner.nextDouble();
        System.out.println("enter the width of the room");
        double width=scanner.nextDouble();
        return new Rectangle(length,width);
    }
    public double calculateAreaofRomm(Rectangle r){
        return r.calculateArea();
    }
}


