package inheritance;

public class InheritanceTEster {

    static final String a="ing";
    public static void main(String[] args) {
        Person person=new Person();
        Employee emp=new Employee();

        System.out.println(a);
        square sq=new square();
        sq.setLength(25);
        System.out.println(sq.calculateParimeter());

    }
}
