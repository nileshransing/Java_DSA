package Java_DSA;

import java.util.ArrayList;
public class Subarray_sum_count {
    
    public static int count=0;
    public static void printsubarr(ArrayList<Integer> list){
        
        for(int i=0;i<list.size();i++){
            System.out.print(list.get(i)+" ");
        }
         System.out.println();
    }
   
   public static void findSubarray( int arr[],int idx, ArrayList<Integer> list,int sum ,int currsum){
       
       if(idx==arr.length){
           if(sum == currsum){
           printsubarr(list);
           count++;
          
           }
            return;
       }
       list.add(arr[idx]);
       findSubarray( arr, idx+1, list, sum, currsum+arr[idx] );
       
       list.remove(list.size()-1);
        findSubarray( arr, idx+1, list, sum,currsum );
   }
    
    public static void main(String args[]){
        
    int arr[] ={1,2,3};
    
    int sum=3;
    
    int currsum=0;
    ArrayList<Integer> list=new ArrayList<>();
    
    
    findSubarray( arr, 0, list, sum,currsum);
     System.out.print("Total "+ count);
    }

    
}
