package decision_structure;

import java.util.Scanner;

public class SalaryCalculator {

    public static void main(String[] args) {
        double salary=1000;
        double bonus=200;
        int quota=10;

        System.out.println("how many sales");

        Scanner scanner=new Scanner(System.in);
        int sales=scanner.nextInt();

        if(sales > quota){
            salary=salary+bonus;
        }

        String grade="a";
        String message="";

        switch(grade){
            case "a":
                message="great";

            case "b":
                message="hi";
                break;

        }

        System.out.println(message);


    }
}
