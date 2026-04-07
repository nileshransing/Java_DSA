package Java_DSA.Java_Online_compiler_practice_code;

 import java.util.Scanner;

public class Palindrom_number {   
    public static void main(String args[]){
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a Number");
        
        int num=sc.nextInt();
        
        // 121;
        int rev =0 ;
        int temp = num;
        while(num>0){
            int digit = num % 10;
            
            rev = rev*10 + digit ;
            
            num= num/10;
        }
        
        if(temp == rev){
            System.out.println("Palindrome");
        }else{
              System.out.println("Not Palindrome");
        }
        
    }

    
}
