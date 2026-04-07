package Java_DSA.Java_Online_compiler_practice_code;


import java.time.LocalDate;
import java.time.DayOfWeek;
import java.util.*;


public class Find_DayOfWeek {
    
    public static void main(String args[]){

        int count =0;
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter a Date");
        
        String input= sc.nextLine();
        int number = Integer.parseInt(input);
        
        try{
        int year = number/10000;
        int month = (number/100) % 100 ;
        int day = number % 100;
        
        LocalDate date = LocalDate.of(year,month,day);
        
        DayOfWeek days = date.getDayOfWeek() ;
       
         System.out.println(days);
         
        }catch (Exception e){
            System.out.println("Enter Valid Date");
        }
         
         // input is like yyyy-mm-dd
        // LocalDate date=LocalDate.parse(input);
        
        //  DayOfWeek days = date.getDayOfWeek() ;
       
        //  System.out.println(days);
    }

    
}
