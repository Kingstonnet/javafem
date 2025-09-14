package Exceptions;

import java.io.File;
import java.io.FileNotFoundException;
import java.util.InputMismatchException;
import java.util.Scanner;

public class MultipleException {

    public static void main(String[] args) {
        File file=new File("files\\number.txt");

        try {
            Scanner filereader = new Scanner(file);
            while(filereader.hasNext()){
                System.out.println(filereader.nextDouble());
            }

        }

        catch(FileNotFoundException e){
            System.out.println(e.getMessage());
        }

        catch(InputMismatchException e){
            System.out.println(e.getMessage());
        }
    }
}
