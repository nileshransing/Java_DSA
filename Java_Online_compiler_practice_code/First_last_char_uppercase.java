package Java_DSA.Java_Online_compiler_practice_code;

public class First_last_char_uppercase {
    
    public static void main(String []args){
        
        String str="good morning a sweety ";
        
        String word[] = str.split(" ");
        
       for(String w:word){
          if(w.length()==1){
             System.out.print( w.toUpperCase()+ " ");
             
            }else{
                System.out.print(
            Character.toUpperCase(w.charAt(0)) +
            w.substring(1,w.length()-1) +
            
            Character.toUpperCase(w.charAt(w.length()-1))
            +" ");
            }
            
       }
    }

    
}
