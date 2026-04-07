package Java_DSA.String_problems;
import java.util.Scanner;
public class Make_First_last_char_Uppercase {

    public static void main(String[] args) {
        
        Scanner sc=new Scanner(System.in);
        System.out.println("Enter a String ");
        String input=sc.nextLine();

        String str[]=input.split(" ");

        for(String word: str){
            if(word.length()==1){
               System.out.print(word.toUpperCase()+" ");
            }else{

                System.out.print(
                    Character.toUpperCase(word.charAt(0)) +
                    word.substring(1,word.length()-1) +
                    Character.toUpperCase(word.charAt(word.length()-1))+ " "
                );
            }    
        }
    }
    
}
