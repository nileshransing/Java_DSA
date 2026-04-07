package Java_DSA.Java_Online_compiler_practice_code;

public class Even_odd_sorting {
    
    public static void main(String args[]){
        
        int arr[] ={2,3,5,7,8};
        
        for(int i=0;i<arr.length;i++){
            if(arr[i] % 2 == 0){
                System.out.print(arr[i]+" ");
            }
           
        }
        for(int i=0;i<arr.length;i++){
            if(arr[i] % 2 !=0){
                System.out.print(arr[i]+" ");
            }
        }
        
    }

    
}
