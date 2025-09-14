package objects;

public class HomeAreaCalculator {

    public static void main(String[] args) {

        var r=new Rectangle();
        r.setLength(50);
        r.setWidth(25);
        double areaofr=r.calculateArea();

        var r1=new Rectangle(50,25);

        double areaofr1=r1.calculateArea();

        System.out.println(areaofr);
        System.out.println(areaofr1);
    }
}
