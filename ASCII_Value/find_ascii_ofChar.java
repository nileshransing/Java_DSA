package Java_DSA.ASCII_Value;

import java.util.Scanner;

public class find_ascii_ofChar {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a char ");
        char ch=sc.next().charAt(0);

       int ascii = (int) ch;
       System.out.println(ascii);
    }
    
}
