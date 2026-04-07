package Java_DSA.Java_Online_compiler_practice_code;

  import java.util.Scanner;

public class first_last_occurence {
    
    public static int first= -1;
    public static int last= -1;
    
    public static void occurence(String str, char element, int idx){
        
        if(idx==str.length()){
             System.out.println(first);
              System.out.println(last);
              return;
        }
        
        char currchar = str.charAt(idx);
        if(currchar == element){
        if(first == -1){
            first=idx;
            
        }
            last = idx;
        
    }
     occurence(str, element,idx+1);
    }
    
    public static void main(String args[]){
        
        System.out.println("Enter String");
        Scanner sc=new Scanner(System.in);
        
        String str=sc.nextLine();
        
         System.out.println("Enter element");
         char element = sc.next().charAt(0);
         
         occurence(str, element, 0);
    }

    
}
