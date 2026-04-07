package Java_DSA.String_problems;
import java.util.*;
public class find_vowels_consonants_spaces {

    public static void main (String args[]){
        
        int vowels=0;
        int  consonants=0;
        int digit=0;
        int spaces= 0;
        int specialchar=0;


        Scanner sc = new Scanner(System.in);
        System.out.println("Enter A string");
        String inputstr= sc.nextLine().toLowerCase();

        for(int i=0; i<inputstr.length();i++){
            char ch=inputstr.charAt(i);

            if(ch == 'a' ||ch== 'e' || ch== 'i' || ch== 'o' ||ch== 'u' ){
                    vowels++;

            }
            else if(ch >= 'a' && ch<='z'){
                consonants++;
            }
            else if(ch >= '0' && ch <= '9'){
                digit++;
            }
            else if(ch == ' '){
                spaces++;
            }
            else{
                specialchar++;
            }
        }
        System.out.println("Vowels "+ vowels);
        System.out.println("consonants "+ consonants);
        System.out.println("digit "+ digit);
        System.out.println("spaces "+ spaces);
        System.out.println("specialchar "+ specialchar);
    }
    
}
