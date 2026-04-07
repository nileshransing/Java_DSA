package Java_DSA.String_problems;

public class Cal_freqn_characters {
    public static void main(String args[]){

        String str="Nilesh Sanjay Ransing";

        int freq[] = new int[26];

        for(int i=0; i<str.length();i++){

            char ch=str.toLowerCase().charAt(i);

            if(ch>='a' && ch<='z'){  // it ignore spaces
            freq[ch - 'a']++;  // convert character to index and move
            }
           
        }
        for(int i=0;i<26;i++){
            if(freq[i] !=0){
                System.out.println((char)(i + 'a') +""  + freq[i] );
            }
        }
    }
    
}
