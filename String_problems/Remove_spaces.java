package Java_DSA.String_problems;

public class Remove_spaces {

    public static void main(String[] args) {
        
        String str="Nielsh Ransing";

        String newstr="";
        int spaces=0;
        for(int i=0;i<str.length();i++){

            char currchar=str.charAt(i);
            if(currchar==' '){
                spaces++;
            }else{
                newstr +=currchar;
            }
        }

        System.out.println("spaces are: "+spaces);
        System.out.println("New String is: "+newstr);
    }
    
}
