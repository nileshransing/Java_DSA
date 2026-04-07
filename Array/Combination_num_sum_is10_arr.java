package Java_DSA.Array;

import java.util.ArrayList;

public class Combination_num_sum_is10_arr {

    public static void findsum( int arr[], int target, int  idx, ArrayList<Integer> list ){

        // print current combination
        if(target==0){
            System.out.println(list);
            return;
        }
        // exit (base condition)
        if(target< 0 || idx==arr.length ){
            return;
        }

        list.add(arr[idx]);
        // include element
        findsum(arr,target - arr[idx], idx+1,  list);

        list.remove(list.size()-1); // backtraking

        // exclude element
        findsum(arr,target, idx+1, list);

    }

    public static void main(String[] args) {
        
        int arr[]= {2,4,5,7,9,1,3};
     System.out.println("All combinations are: ");
        int target= 10;

        ArrayList<Integer> list= new ArrayList<>();

        findsum(arr,10, 0,  list);
    }
    
}
