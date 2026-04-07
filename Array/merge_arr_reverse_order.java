package Java_DSA.Array;

public class merge_arr_reverse_order {

    public static void main(String[] args) {
   
        
        int arr1[]={1,4,6,9};
        int arr2[]={5,7,9,14};

        int n=arr1.length;
        int m=arr2.length;

        int merge[] = new int [n+m];

        int k=0, i=arr1.length-1, j=arr2.length-1;

        while (i>=0 && j>=0) {
            
            if(arr1[i]>arr2[j]){
                merge[k]=arr1[i];
                i--;
               
            }else{
                merge[k]=arr2[j];
                j--;
            
            }
            k++;
        }
        // remaining element of arr1
        while (i>=0) {
           merge[k] = arr1[i];
           i--;
           k++;  
        }

        // remaining element of arr2
        while (j>=0) {
            merge[k] = arr2[j];
            j--;
            k++;
        }

        // print merge array
        for(int element: merge){
            System.out.print(element+" ");
        }

    }
    
}

 