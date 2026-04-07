package Java_DSA.User_Input;

import java.util.Scanner;

public class arr_input {

    public static void main(String []args){

        // User Input
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter Size of Array ");
        int n =sc.nextInt();

        System.out.println("Enter array");
        int  num[] = new int[n];

        // take integer arr form user of n numbers
        for(int i=0;i<n;i++){
             num[i] =sc.nextInt();
        }

        // print user arr
        for(int s:num){
            System.out.print(s+" ");
        }
        // for(int i=0;i<n;i++){
        //     System.out.println(str[i]);
        // }

    }
    
}
