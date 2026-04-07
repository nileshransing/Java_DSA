package Java_DSA.Java_Online_compiler_practice_code;

public class leap_year {


    
    public static void main(String args[]){
        int year=800;
        
        if(year % 400 ==0){
            System.out.println(year+" leap year");
        }else if(year % 4==0 && year % 100 !=0){
             System.out.println(year+" leap year");
        }else{
             System.out.println(year+" Not leap year");
        }
    }

    
}
