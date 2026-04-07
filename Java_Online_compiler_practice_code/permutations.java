package Java_DSA.Java_Online_compiler_practice_code;

    import java.util.*;

public class permutations {
    
    public static void printall(String str, String permutation){
        
        if(str.length()==0){
            System.out.println(permutation);
            return;
        }
        
        for(int i=0;i<str.length();i++){
            char currchar= str.charAt(i);
            
            String newstr= str.substring(0,i) + str.substring(i+1);
            
            printall(newstr, permutation+currchar);
        }
    }
    
    public static void main(String args[]){
        
        String str= "abc";
        
        printall(str,"");
    }

    
}
