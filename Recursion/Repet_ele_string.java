package Java_DSA.Recursion;

public class Repet_ele_string {

    public static void main(String[] args) {
        
        String str="Nilesh Ransing";
        char element='i';
       int num = 0;


        for(int i=0;i<str.length();i++){
 
            if(element == str.charAt(i)){
               num++;
            }
            
        }
        System.out.println(" i comes  "+num);
    }
    
}
