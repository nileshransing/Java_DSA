package Java_DSA.Java_Online_compiler_practice_code;
   import java.util.*;
public class Union_Intersection_arr {
    
    public static void main(String args[]){
        
        int arr1[]={1,2,4,2};
        int arr2[] = {2,6,8,0,4,6};

        int count =0; // to ckeck count of common element
        
    HashSet<Integer> set =new HashSet<>();
     HashSet<Integer> result =new HashSet<>(); // it used to store common element in both arrays
          
    // intersection (common element of both array)
        for(int i=0;i<arr1.length;i++){
            set.add(arr1[i]);
        }

        for(int i=0;i<arr2.length;i++){
            if(set.contains(arr2[i])){
              result.add(arr2[i]);

                // check common element count
                count++;
                set.remove(arr2[i]);
            }
        } 
        System.out.println(result);

        System.out.println(count);

//  Union of array --> all element but only once
        // for(int i=0;i<arr1.length;i++){
        //     set.add(arr1[i]);
        // }
        // for(int i=0;i<arr2.length;i++){
        //     set.add(arr2[i]);
        // }
        
        // System.out.println(set);
    }
}

