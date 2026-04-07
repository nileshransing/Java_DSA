package Java_DSA.Java_Online_compiler_practice_code;

public class First_last_occurence_arr {
    
    // first occurence 
    public static int firstOcc(int arr[], int target,int start,int end, int first){
        
        while(start <=end){
            int mid = (start +end )/2;
            
            if(target == arr[mid]){
               first = mid;
               end = mid-1;
               
            }else if(target > arr[mid]){
                start = mid+1;
                
            }else{
                end = mid -1;
            }
        }
          return first;
    }

    //  last occurence
     public static int lastOcc(int arr[], int target,int start,int end, int last){
        
        while(start <=end){
            int mid = (start +end )/2;
            
            if(target == arr[mid]){
               last = mid;
               start =mid +1;
               
            }else if(target > arr[mid]){
                start = mid+1;
                
            }else{
                end = mid -1;
            }
        }
          return last;
    }
    
    public static void main(String args[]){
        
        int arr[] = {-1,3,5,6,9,9,9,12};// array must be sorted
      
      int n=arr.length;
      int start=0;
      int end = n-1;
      int target = 9;
    
    int first=-1;
    int last =-1;
    
   int result = firstOcc(arr,9,start,end,first);
   System.out.println("Fist Occurence at idx "+result);
   
   int result2 = lastOcc(arr,9,start,end,last);
   System.out.println("last Occurence at idx "+result2);
  
    }

    
}
