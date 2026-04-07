package Java_DSA.Java_Online_compiler_practice_code;

public class max_subarray_sum_kadane {
    
    public static void main(String args[]){
        
        int arr[]={4,10,-14,1,8,-4};
        
        int maxsum=arr[0];//Integer.MIN_VALUE;
        int currsum=arr[0];
        
        // Here in loop we start with 1 bcz we already take current sum as 0 index 
        for(int i=1;i<arr.length;i++){
            
            currsum= Math.max(currsum + arr[i], arr[i]);
            
            maxsum = Math.max(currsum,maxsum);
            
        }

        System.out.println("Max Subarray Sum: "+maxsum);

    }

    
}
