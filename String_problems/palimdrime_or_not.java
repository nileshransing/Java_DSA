package Java_DSA.String_problems;

import java.util.Scanner;

public class palimdrime_or_not {
    public static void main(String[] args) {
        System.out.println("Enter a String ");

        Scanner sc= new Scanner(System.in);

        String inputstr = sc.nextLine();

        String rev="";
        for(int i=inputstr.length()-1;i>=0;i--){

            char currchar= inputstr.charAt(i);

            rev +=currchar;
        }
        if(inputstr.equals(rev)){
            System.out.println("Palindrome");

        }else{
            System.out.println("Not Palindrome");
        }
    }

    
}
