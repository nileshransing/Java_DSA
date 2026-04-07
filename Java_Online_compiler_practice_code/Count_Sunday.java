package Java_DSA.Java_Online_compiler_practice_code;


import java.time.LocalDate;
import java.time.DayOfWeek;

public class Count_Sunday {

    
    public static void main(String args[]){
        int year = 2028;
        int count =0;
        
    //    int month =1;
        for(int month=1;month<=12;month++){
            
        int days= LocalDate.of(year,month,1).lengthOfMonth();
            
            for(int day=1; day<=days;day++){
                
                LocalDate date = LocalDate.of(year,month,day);
                
               if( date.getDayOfWeek() == DayOfWeek.SUNDAY){
                   count++;
               }
             
            }
            
       }
       
        System.out.println("Total Sunday "+count);
    }

    
}
