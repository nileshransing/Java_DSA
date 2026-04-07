package Java_DSA.Java_Online_compiler_practice_code;

  import java.util.*;
  
public class Missing_num_with_duplicate {

    
    public static void main(String args[]){
        
       
       int arr[]= {1,2,2,4,5};
       
       HashSet<Integer> set= new HashSet<>();
       
       for(int a:arr){
           set.add(a);
       }
      // System.out.println(set);
       
       int n =set.size()+1;
       
       int natural_sum= n*(n+1)/2;
       
       int sum=0;
       
       for(int s:set){
           sum +=s;
       }
       System.out.println(natural_sum - sum);
       
    }

    
}
