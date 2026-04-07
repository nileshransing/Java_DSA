package Java_DSA.Java_Online_compiler_practice_code;

public class Rotate_arr_by_k_position {
    
    public static void reverse(int arr[], int i,int j){
        
        while(i<j){
            int temp= arr[i];
            arr[i] = arr[j];
            arr[j]= temp;
            i++;
            j--;
        }
    }
    
    public static void main(String args[]){
        
        // move here in left side by 2 postions
        int arr[] = {0,9,3,5,6};
        int n=arr.length;
        int k=2;
        k %=n;
        
      // move here in left side element by 2 postions
      reverse(arr,0,k-1); //Reverse first k elements
      reverse(arr,k,n-1); //Reverse remaining elements
      reverse(arr,0,n-1); //  Reverse full array
       
       // move  right side element by 2 postions
    // reverse(arr,0,n-1); //  Reverse full array
    // reverse(arr,0,k-1); //Reverse first k elements
    // reverse(arr,k,n-1); //Reverse remaining elements
 
        
       
        
        for(int a:arr){
            System.out.print(a+" ");
        }
    }

    
}
