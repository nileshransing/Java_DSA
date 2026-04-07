package Java_DSA.Recursion;

public class First_last_Occurence_of_elem_str {
        public static int first=-1;
        public static int last=-1;

    // find the occurence of element
        public static void findeleOccurence(String str, int idx, char element){
        if(idx==str.length()){
            System.out.println("First index "+first);
            System.out.println("last Index "+last);
            return;
        }

        char currchar = str.charAt(idx);

        if(currchar == element){
            if(first == -1){
                first = idx;
            }
                last =idx;  
        }

        findeleOccurence(str, idx+1, element);
    }

    public static void main(String[] args) {
        String str= "abcda";
        char element = 'a';

        findeleOccurence(str, 0, element);

    }
    
}
