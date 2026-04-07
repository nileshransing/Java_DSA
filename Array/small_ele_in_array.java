package Java_DSA.Array;

public class small_ele_in_array {

    public static void main(String[] args) {
        int arr[]= {2,5,7,1,11};

        int small=arr[0];
        for(int i=0;i<arr.length;i++){

            if(arr[i] < small){
            small = arr[i];
            }
           
        }
        System.out.println(" Smallest element "+ small);
    }
    
}
