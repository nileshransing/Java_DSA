package Java_DSA.Java_Online_compiler_practice_code;

 import java.util.HashSet;
public class removeDuplicate_str {

    public static boolean arr[] =new boolean[26];
    
    public static void removeduplicate(String str, int idx,String newstr){
        
        if(idx==str.length()){
            System.out.println(newstr);
            return;
        }
        char curr=str.charAt(idx);
        
        // logic
        if(arr[curr - 'a'] == true){
            removeduplicate(str,idx+1,newstr);
        }else{
            newstr +=curr;
            arr[curr -'a'] = true;
            removeduplicate(str, idx+1, newstr);
        }
        
    }
    
    public static void main(String args[]){
        
        // Without hashset
          String str="abdndsaa";
        System.out.println("New String is: ");
        removeduplicate(str,0,"");
        

        // Using Hashset
        
    //     String str="Nilesh Ransing";
     
    //     String result="";
        
    //     HashSet<Character> set = new HashSet<>();
        
    //     for(char ch:str.toCharArray()){
            
    //         if(!set.contains(ch)){
    //             set.add(ch);
                
    //             result +=ch;
    //         }
    //     }
    //     System.out.println(result);
     }

    
}
