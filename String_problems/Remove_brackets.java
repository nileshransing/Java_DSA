package Java_DSA.String_problems;

public class Remove_brackets {

    public static void main(String[] args) {
        
        String str="(a+ (b-c)*2bc)";
String newstr="";
        for(int i=0;i<str.length();i++){
            char currchar= str.charAt(i);

            if(currchar =='(' || currchar==')'){
                continue;
            }else{

                newstr +=currchar;
            }
        }
        System.out.println("New String is: "+newstr);
    }
    
}
