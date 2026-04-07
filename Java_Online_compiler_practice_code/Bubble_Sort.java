package Java_DSA.Java_Online_compiler_practice_code;

public class Bubble_Sort {
    
    public static void main(String args[]){
        
        int arr[] = {7,8,3,1,2};
        
        for(int i=0;i<arr.length-1;i++){

            for(int j=0;j<arr.length-i-1;j++){

                // swap
                if(arr[j]>arr[j+1]){

                    int temp = arr[j];
                    arr[j] = arr[j+1];
                    arr[j+1] = temp;
                }
            }
        }
        // Print sorted array
        for(int a:arr){
            System.out.print(a+" ");
        }
    }

    
}
