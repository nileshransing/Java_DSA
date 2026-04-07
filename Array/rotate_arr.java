package Java_DSA.Array;

public class rotate_arr {

    public static void rotatearr(int arr[], int i, int j){

        while(i<j){
            int temp=arr[i];
            arr[i]=arr[j];
            arr[j]=temp;
            
            i++;
            j--;
        }
    }
    public static void main(String[] args) {
        
        int arr[]= {3,5,2,5,7,3,9};
        int n=arr.length;
        int k=3;
        k%=n;
     
        rotatearr(arr, 0,k-1);
        rotatearr(arr, k, n-1);
        rotatearr(arr, 0, n-1);

        // Print roteted array

    for(int a:arr){
    System.out.print(a+" ");
    }
    }
    
}
