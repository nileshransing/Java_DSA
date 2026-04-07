package Java_DSA.Java_Online_compiler_practice_code;

public class arr_sorted {
    
    public static boolean issorted(int arr[], int idx){
        
        if(idx==arr.length-1){
            return true;
        }
        
        if(arr[idx] <= arr[idx+1]){
            return issorted(arr,idx+1);
        }else{
            return false;
        }
    }
    
    public static void main(String args[]){
        
        int arr[] ={1,4,5,6,8};
        
       boolean result = issorted(arr,0);
       System.out.println(result);
    }
    

    
}
