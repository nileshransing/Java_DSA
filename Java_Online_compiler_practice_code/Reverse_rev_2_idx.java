package Java_DSA.Java_Online_compiler_practice_code;

import java.util.*;
public class Reverse_rev_2_idx{
    
    public static void main(String args[]){
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter size of arr");
        int n=sc.nextInt();
        System.out.println("Enter array");
        int arr[]=new int[n];
        
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
       
    //   Reverse only two index of array
       int i=2, j=4;
       while(i<j){
           int temp=arr[i];
           arr[i] = arr[j];
           arr[j] = temp;
           i++;
           j--;
       }
       
       for(int a:arr){
             System.out.print(a+" ");
       }
       
    //   Reverse array using for loop(use reverse loop)
        // for(int i=arr.length-1;i>=0;i--){
        //       System.out.print(arr[i]+" ");
        // }
    }
}