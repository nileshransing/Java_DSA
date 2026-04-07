package Java_DSA.Java_Online_compiler_practice_code;

  import java.util.HashSet;
public class printSubsequences {

    // print all unique subsequences
    public static void printunique(String str, String newstr, int idx,HashSet<String> set){
        
        if(idx==str.length()){
            if(set.contains(newstr)){
                return;
            }else{
                set.add(newstr);
                System.out.println(newstr);
                return;
            }
        }
        
        
        char currchar= str.charAt(idx);
        
        printunique(str, newstr+currchar, idx+1,set);
        
        printunique(str,newstr,idx+1,set);
    }
    
    public static void main (String args[])
{
    String str="abc";
    HashSet<String> set = new HashSet<>();
    
    printunique(str,"",0, set);
    
    
}
    
}
    

