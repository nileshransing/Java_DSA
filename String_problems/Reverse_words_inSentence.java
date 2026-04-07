package Java_DSA.String_problems;

public class Reverse_words_inSentence {

    public static void main(String[] args) {
        System.out.println();
        String str="Nilesh Ransing";

        String []words=str.split(" ");

        for(int i=words.length-1;i>=0;i--){

            System.out.print(words[i]+" ");
        }
    }
    
}
