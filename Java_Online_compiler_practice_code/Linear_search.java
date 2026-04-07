package Java_DSA.Java_Online_compiler_practice_code;

public class Linear_search {
    
    public static void main(String args[]){
        
        int arr[] = {7,8,3,1,23,23,2};
      
      int target=23;
      boolean found =false;
      
      for(int i=0;i<arr.length;i++){
          
          if(target==arr[i]){
              System.out.println("Element found at idx "+i);
             found =true;
             break;
          }
      }

       if(!found ){
            System.out.println("Element Not found ");
       }
     
    }

    
}
