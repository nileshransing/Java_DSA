package Java_DSA.Java_Online_compiler_practice_code;


    import java.util.Scanner;

public class Palindrome_string {
    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String");
        
        String str = sc.nextLine();
        
        str = str.toLowerCase();
        String rev ="";
        
        for(int i=str.length()-1; i>=0;i--){

            char currchar = str.charAt(i);
            rev +=currchar;
        }
        // System.out.println(rev);

        if(str.equals(rev)){
            System.out.println("Palindrome");
        }else{
            System.out.println("Not Palindrome");
        }
    }

    
}
