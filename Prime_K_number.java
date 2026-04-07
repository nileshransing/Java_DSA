package Java_DSA;

import java.util.*;
public class Prime_K_number {

    

    
    public static void main(String args[]){
        // 2,3,5,7,11,13,17,19
        int n=8;
        int num=2;
        int count=0;
        
       
       while(true){

           boolean isprime = true;
           
            for(int i=2;i<num;i++){
            
            if(num % i == 0){
                isprime = false;
                break;
            }
        }
        
        if(isprime){
            count++;
            if(count == n){
                System.out.println(num);
                break;
            }
        }

        num++;
        
       }
  
    }

    
}
