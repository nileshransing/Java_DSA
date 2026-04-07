package Java_DSA.Array;
import java.util.*;
public class Remove_dupliciate {
    public static void main(String[] args) {
        
        int arr[] ={2,4,5,6,7,8,5,2};

        HashSet<Integer> set= new HashSet<>();

        for(int a: arr){
           
                set.add(a);
                    
        }
        System.out.println(set);
    }
    
}
