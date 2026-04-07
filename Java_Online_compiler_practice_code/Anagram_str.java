package Java_DSA.Java_Online_compiler_practice_code;
 import java.util.*;
public class Anagram_str {

    
    public static void main(String args[]){
        String str1="BAT";
        String str2="Act";
        
        char arr1[]=str1.toLowerCase().toCharArray();
         char arr2[]=str2.toLowerCase().toCharArray();
         
         Arrays.sort(arr1);
           Arrays.sort(arr2);
           
           if(Arrays.equals(arr1,arr2)){
               System.out.println("Anagram");
           }else{
               System.out.println("Not Anagram");
           }
    }
}

    

