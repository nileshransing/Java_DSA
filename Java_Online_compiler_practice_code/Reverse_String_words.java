package Java_DSA.Java_Online_compiler_practice_code;
   import java.util.*;
public class Reverse_String_words {

     // reverse using Recursion
    // public static void reverse(String str,int idx){
    //     if(idx<0){
    //         return;
    //     }

    //     System.out.print(str.charAt(idx));
    //     reverse(str,idx-1);
    // }
    
    public static void main(String args[]){
    
    // String str="nilesh ransing";
    // int n=str.length();
    // function call
  //  reverse(str, str.length()-1);
    

    // Reverse Words in sentence

    String words="Nilesh Sanjay Ransing";
    String arr[] = words.split(" ");
     for(int i=arr.length-1;i>=0;i--){
        System.out.print(arr[i]+" ");
     }
    
   
    
     // reverse using Loop
     
    // for(int i=str.length()-1;i>=0;i--){
    //     System.out.print(str.charAt(i));
    // }
  
}
    

    
}
