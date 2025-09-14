package streams;

import java.util.List;
import java.util.stream.Collectors;

public class streamoperations {

    static List<String> veggies= List.of("spinach","cabbage","eas","carrots","green beans","brosel spo","sapotta");

    public static void main(String[] args) {
        anymatchdemo();
        allmatchdemo();
        filterdemo();
       // mapDemo();
        reduceDemo();
    }

    public static void anymatchdemo(){
        boolean fnd=veggies.stream().anyMatch((v)->v.contains(" "));
        System.out.println(fnd);

    }

    public static void allmatchdemo(){
        boolean fnd=veggies.stream().allMatch((v)->v.contains("s"));
        System.out.println(fnd);
    }

    public static void filterdemo(){
        veggies.stream()
                .filter((m)->m.startsWith("s"))
                .forEach((a)-> System.out.println(a));
    }

    public static void mapDemo(){
        veggies.stream()
                .map((v)->v.toUpperCase())
                .forEach((a)-> System.out.println(a));
    }

    public static void reduceDemo(){
        var d=veggies.stream().sorted()
                .reduce("",(a,b)->a+"|"+b);
        System.out.println(d);
    }

    public static void collectdemo(){
      var abc=  veggies.stream()
                .filter((v)->v.endsWith("s"))
                .collect(Collectors.toList());
    }

    public static void multioperatyiondemo(){
        veggies.stream()
                .sorted()
                .filter((v)->v.startsWith("c"))
                .map((s)->s.toUpperCase());
    }
}
