package arrays;

import java.util.Arrays;
import java.util.Random;

public class LOtteryTicket {

    private static final int LENGTH=6;

    private static final int MAX_TICKET=69;

    public static void main(String[] args) {
        int[] ticket=generateNumbers();
        printTickets(ticket);
    }

    public static int[] generateNumbers(){
        int[] ticket=new int[LENGTH];
        Random random=new Random();
        for(int i=0;i<LENGTH;i++){
            int randomnumber;

            do{
                randomnumber   = random.nextInt(1,MAX_TICKET);
            }while(search(ticket,randomnumber));

            ticket[i]=randomnumber;
        }
        return ticket;
    }

    public static boolean search(int[] array,int numbertosearchfor){
        for(int value:array){
            if(value==numbertosearchfor)
                return true;
        }

        return false;
    }

    public static void printTickets(int[] array){
        Arrays.sort(array);
        for(int value:array){
            System.out.print(value + ",");
        }

    }

}
