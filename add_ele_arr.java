package Java_DSA;

 import java.util.*;
public class add_ele_arr {

   

    
    public static void main(String args[]){
        // 2,3,5,7,11,13,17,19
      
      
      int arr[] ={2,4,6,77};
      
      int val=23;
      int a=arr.length;
      int pos=2;
      
     int newarr[] = new int[arr.length+1];
      for(int i=0;i<2;i++){
          newarr[i] =arr[i];
      }
      newarr[pos] = val;
      
       for(int i=pos;i<a;i++){
          newarr[i+1] =arr[i];
      }
      for(int n:newarr){
          System.out.print(n+" ");
      }
    }

    
}
