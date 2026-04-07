package Java_DSA.String_problems;

import java.util.Scanner;
import java.util.Arrays;
public class Check_Anagram {
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter Two String ");
        String str1= sc.nextLine();
        String str2 =sc.nextLine();

        char arr1[] =str1.toLowerCase().toCharArray();
        char arr2[] = str2.toLowerCase().toCharArray();

        Arrays.sort(arr1);
        Arrays.sort(arr2);

        // System.out.println(ch1);
        // System.out.println(ch2);

        if(Arrays.equals(arr1, arr2)){
            System.out.println("Anagram ");
        }else{
            System.out.println("Not ANagram");
        }
        
    }
    
}
