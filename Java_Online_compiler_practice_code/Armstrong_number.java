package Java_DSA.Java_Online_compiler_practice_code;


    import java.util.*;
    
public class Armstrong_number {
    
    public static void main(String args[]){
        
        Scanner sc = new Scanner(System.in);
        System.out.println("Enter a Number");
        
        int num=sc.nextInt();
        int temp=num;
        
        int sum=0;
        int digit=0;
        
        // this used only for count of digits
        int n=num;
        while(n>0){
            digit++;
            n = n/10;
        }
        
        // sum of all digits with respect to count
        while(num>0){
          int  r = num % 10 ;  // get last digit of num
          
            sum += Math.pow(r,digit);  // r= number, digit= power (of that number)
            
         num = num /10;  // remove the last digit from number
            
        }
        
        if(temp == sum){
            System.out.println("Armstrong Number");
        }else{
              System.out.println("Not Armstrong Number");
        }
    }

    
}
