package Java_DSA.Java_Online_compiler_practice_code;

public class Selection_sort {
    
    public static void main(String args[]){
        
        int arr[] = {-7,8,3,0,1,2};
        
      for(int i=0;i<arr.length-1;i++){
          int smallest=i;
          
          for(int j=i+1;j<arr.length;j++){
              if(arr[smallest] >arr[j]){
                  smallest =j;
              }
          }
        //   Swap element
            int temp = arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;
      }
      
    //   print element
        for(int a:arr){
            System.out.print(a+" ");
        }
    }
}
    

