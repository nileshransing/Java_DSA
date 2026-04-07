package Java_DSA.Array;

import java.util.Scanner;

public class find_second_largest {

    public static void main(String[] args){

        Scanner sc= new Scanner(System.in);

        String input= sc.nextLine();

        int first=Integer.MIN_VALUE;
        int second= Integer.MIN_VALUE;

        String []str= input.split("\\s+");

        for(String s: str){
            int num=Integer.parseInt(s);

            if(num > first){
                first =num;

                  second =first;
            }
            else if (num> second && num !=first){

                second=num;
            }
        }
        if(second == Integer.MIN_VALUE)
        {
            System.out.println("No second element ");
        }
        else{
            System.out.println(" Second Largest " +second);
        }
        
        //System.out.println(second);
    }
    
}
