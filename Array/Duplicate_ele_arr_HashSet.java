
package Java_DSA.Array;

import java.util.*;
class Duplicate_ele_arr_HashSet {

    public static void main(String args[]){

        int arr[] = {2,4,5,2,4,5,6,7};

        HashSet<Integer> set= new HashSet<>();

        for(int num:arr){
            if(set.contains(num)){
                System.out.println("Duplicate "+num);
            }else{
                set.add(num);
            }
        }
        
    }
    
}