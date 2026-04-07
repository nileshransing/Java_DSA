package Java_DSA.Java_Online_compiler_practice_code;

public class Count_freq_char {
    
    public static void main (String args[]){
        
        String str= "NILESHransing";
        str= str.toLowerCase();
        int freq[] = new int[26];
        
        for(int i=0;i<str.length();i++){
            
            char ch=str.charAt(i); //current char
            ch=Character.toLowerCase(ch);
            
            if(ch>='a' && ch<='z'){   
            freq[ch -'a']++; // conver character to index
            }
           
        }

        // for(int f:freq){
        //     System.out.print(f+" ");
        // }

        for(int i=0;i<26;i++){
             if(freq[i] !=0){

            System.out.println(  (char)(i+'a') + "  "+ freq[i]  );
           }    
        }
    }

    
}
