package Java_DSA.Java_Online_compiler_practice_code;
 import java.util.*;

public class Find_Duplicate_ele_arr {
    public static void main(String args[]){
        
        // User input of n size array
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter size of array");
        int n=sc.nextInt();
        
        System.out.println("Enter array");
        int arr[] =new int[n];
        for(int i=0;i<n;i++){
            arr[i]=sc.nextInt();
        }
         for(int a:arr){
            System.out.print(a+" ");
        }
       
        Arrays.sort(arr); // first sort the array
        
     // then comapare with adjecent element if same print it
        for(int i=0;i<arr.length-1;i++){
            if(arr[i] == arr[i+1]){
                System.out.println("Duplicate element is "+arr[i]);
            }
        }
    }

    
}
