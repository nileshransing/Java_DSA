package Java_DSA.String_problems;

public class Remove_vowels {
    public static void main(String[] args) {
        
        String str="NIlESH";

        String newstr="";
        for(int i=0;i<str.length();i++){

            char ch= str.toLowerCase().charAt(i);
            if(ch=='a' || ch=='e' || ch=='i' || ch=='o'|| ch=='u'){

                continue;
            }
            else{
                newstr +=ch;
            }
        }
        System.out.println("New String is: "+newstr);
    }
    
}
