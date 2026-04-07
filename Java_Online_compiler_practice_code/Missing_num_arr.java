package Java_DSA.Java_Online_compiler_practice_code;


import java.util.*;
public class Missing_num_arr {
    
    public static void main(String args[]){
        
        // it works only 1 to n contines natural numbers
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of array");
        int a=sc.nextInt();
        
        int arr[] = new int[a];
        System.out.println("Enter array");
        
        for(int i=0;i<a;i++){
            arr[i] = sc.nextInt();
        }
       int n=arr.length +1;
        
        int arr_sum=0;
        int natural_num_sum=n*(n+1)/2;
        
        for(int i=0;i<arr.length;i++){
            arr_sum += arr[i];
        }
        
        System.out.println("Misisng number is "+  (natural_num_sum - arr_sum)   );
    }

    
}
