package Java_DSA.Java_Online_compiler_practice_code;

import java.util.*;
public class count_Vowels {
   
    
    public static void main(String args[]){
        
       Scanner sc= new Scanner(System.in);
        
        System.out.println("Enter String");
        
        int vowels=0;
        int consonants=0;
        int spaces=0;
        String str=sc.nextLine().toLowerCase();
        
        for(int i=0;i<str.length();i++){
            char ch = str.charAt(i);
            
            if(ch=='a'|| ch=='e'|| ch=='o'|| ch=='i'|| ch=='u'){
                    
                    vowels++;
            }
            else if(ch >='a' && ch<='z' ){
                consonants++;
            }else{
                spaces++;
            }
        }
        System.out.println(vowels);
          System.out.println(consonants);
            System.out.println(spaces);
    }

    
}
