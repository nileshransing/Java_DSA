package Java_DSA.Recursion;

import java.util.HashSet;

public class Unique_subsequences_str {

    
    public static void Unique_Subsequences(String str, int idx, String newString, HashSet<String> set){

        if(idx== str.length()){
            if(set.contains(newString)){
                return;
            }else{

                System.out.println(newString);
                set.add(newString);
                 return;
            }
         
        }

        char currchar= str.charAt(idx);
        // add characher
        Unique_Subsequences(str, idx+1, newString + currchar, set);
        // not add
        Unique_Subsequences(str, idx+1, newString, set);
    }

    public static void main(String[] args) {
        
        String str="aaa";
        System.out.println("Unique Subsequences are : ");
        HashSet<String> set= new HashSet<>();
        Unique_Subsequences(str, 0, "", set);

    }
    
}
