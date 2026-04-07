package Java_DSA.Java_Online_compiler_practice_code;

 import java.util.ArrayList;
public class Subarray_print_equal_K {
  
    // recursion
    public static void findSubarray(int arr[], int idx, int target, ArrayList<Integer> list){
        
        if(target==0){
            System.out.println(list);
            return;
        }
        if(target<0 || idx==arr.length){
            return;
        }
        
        list.add(arr[idx]);
        findSubarray(arr,idx+1,target-arr[idx],list);
        
        list.remove(list.size()-1);
        findSubarray(arr,idx+1,target,list);
    }
    
    public static void main(String args[]){
        
        int arr[] ={2,3,5,7,8};
        int target= 10;
        ArrayList<Integer> list = new ArrayList<>();
        
        findSubarray(arr,0,10,list);
    }

    
}
