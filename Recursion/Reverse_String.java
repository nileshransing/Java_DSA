package Java_DSA.Recursion;

public class Reverse_String {

    public static void printrev(String str, int idx){
        if(idx < 0 ){
           
            return;
        }
        System.out.print(str.charAt(idx));
        printrev(str, idx-1);
        
    }

    public static void main(String[] args) {
        System.out.println(" The String is: ");
        String str="n";

        printrev(str, str.length()-1);



            // using reverse for loop 
    //    for(int i=str.length()-1;i>=0;i--){
    //     System.out.print(str.charAt(i));
    //    }

    }
    
}
