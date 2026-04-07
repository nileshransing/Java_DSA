package Java_DSA.Recursion;

public class Subsequences_str {

    public static void subsequences(String str, int idx, String newString){

        if(idx==str.length()){
            System.out.println(newString);
            return;
        }

        char currchar=str.charAt(idx);
        // to be
        subsequences(str, idx+1, newString+currchar);

        // not to be
        subsequences(str, idx+1, newString);
    }

    public static void main(String[] args) {
        
        String str="abdc";
        System.out.println();
        subsequences(str, 0, "");
    }
    
}
