package Java_DSA.Java_Online_compiler_practice_code;

public class Insertion_sort {
    
    public static void main(String args[]){
        
        int arr[] = {7,8,3,1,2};
        
        // first element is sorted so start at index 1
     for(int i=1;i<arr.length;i++){
         int current = arr[i];
         int j=i-1;
         
         while(j>=0 && current < arr[j]){
             
             arr[j+1] =arr[j];
             j--;
         }
         arr[j+1] = current;
     }
      
    //   print element
        for(int a:arr){
            System.out.print(a+" ");
        }
    }

    
}
