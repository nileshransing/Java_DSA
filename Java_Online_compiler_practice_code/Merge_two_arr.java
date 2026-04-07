package Java_DSA.Java_Online_compiler_practice_code;


    import java.util.*;
public class Merge_two_arr {  
    public static void main(String args[]){
        
        int arr1[]={2,3,4,8};
        int arr2[]={1,2,5,9,11};
        int n=arr1.length;
        int m =arr2.length;
        
        int merge[] =new int[n+m];
        int i=0,j=0,k=0;
        
        while(i<n && j<m){
            if(arr1[i]<arr2[j]){
                merge[k]=arr1[i]; // asending order
                i++;
            }else{
                merge[k]= arr2[j];
                j++;
            }
            k++;
        }
        while(i<n){
            merge[i]=arr1[i];
            j++;
            k++;
        }
        while(j<m){
            merge[k]=arr2[j];
            j++;
            k++;
        }
        
        // for unique array merge
        // HashSet<Integer> set= new HashSet<>();
        // for(int a: merge){
        //     set.add(a);
        // }
        
        for(int element: merge){
            System.out.print(element+" ");
        }
    }

    
}
