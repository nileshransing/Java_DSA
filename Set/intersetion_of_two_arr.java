package Java_DSA.Set;

import java.util.*;
public class intersetion_of_two_arr {

    public static  int intersection(int arr1[], int arr2[]){
    HashSet<Integer> set=new HashSet<>();
    int count = 0;

    for(int i=0; i<arr1.length;i++){
        set.add(arr1[i]);
    }
    for(int j=0;j<arr2.length;j++){
        if(set.contains(arr2[j])){
            count++;
           set.remove(arr2[j]);
        }      
    }
   
     return count;
    }
    public static void main(String[] args) {
       int arr1[] = {3,6,8,2};
       int arr2[] = {3,5,7,4,3,2};
       System.out.println();
      int result = intersection(arr1, arr2);
      System.out.println("common element in arr: "+result);
    }
}
