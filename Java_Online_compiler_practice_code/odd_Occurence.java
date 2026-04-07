package Java_DSA.Java_Online_compiler_practice_code;

public class odd_Occurence {

    public static void main(String args[]){
        
        int arr[] ={2,4,4,6,6,2,11};
        
        int result=0;
        
        for(int num:arr){
            result = result ^ num;
        }  
        
        // ^ this XOR Same → 0
         //           Different → 1
        //   it works on bit same element cancel each other and remain different
        
         System.out.println();
        System.out.println(result);
    }
}
    

