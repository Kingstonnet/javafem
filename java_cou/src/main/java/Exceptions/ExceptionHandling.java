package Exceptions;

import java.io.File;
import java.io.IOException;

public class ExceptionHandling {

    public static void main(String[] args) {
        File file=new File("resources/nonexixt.txt");
        try {
            file.createNewFile();
        }

        catch(IOException e){
            System.out.println("error ocurred" + e.getMessage());
        }

    }
}
