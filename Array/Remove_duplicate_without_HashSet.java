package Java_DSA.Array;
import java.util.*;
public class Remove_duplicate_without_HashSet {
    
    public static void main(String[] args) {
        
        int arr[]={2,5,6,7,3,2,8};

        Arrays.sort(arr);
        int j=0;

        for(int i=0;i<arr.length-1;i++){

            if(arr[i] != arr[i+1]){
                arr[j] =arr[i];
                j++;
            }
        }
        arr[j]=arr[arr.length-1];

        System.out.println("unique array is ");
        for(int i=0; i<=j;i++){

            System.out.print(arr[i]+" ");
        }

    }
}
