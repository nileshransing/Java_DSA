package Java_DSA.Array;

import java.util.Scanner;

public class Duplicate_ele_arr {

    public static void main(String[] args) {
        // Scanner sc= new Scanner(System.in);

        // System.out.println("Enter a array lenght");
        // int n=sc.nextInt();

        // System.out.println("Enter array");
        // int arr[] =new int[n];

        int arr[] ={2,4,5,5,8,9};

        // for(int i=0;i<arr.length;i++){  // taking user input
        //     arr[i]=sc.nextInt();
        // }

        for(int i=0; i<arr.length;i++){
            for(int j=i+1;j<arr.length;j++){

                if(arr[i]==arr[j]){

                    System.out.print(arr[i] +" ");
                }
            }
        }
    }
    
}
