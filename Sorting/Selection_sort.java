package Java_DSA.Sorting;

public class Selection_sort {

    public static void main(String[] args) {
        // Time complecity O(n^2)
        int arr[] = {3,8,5,1,9};

        for(int i=0; i<arr.length-1;i++){

            int smallest= i;

            for(int j=i+1; j<arr.length;j++){

                if(arr[smallest] > arr[j]){
                smallest = j;
            }
        }

            int temp =arr[smallest];
            arr[smallest] = arr[i];
            arr[i] = temp;

        }

       for(int i=0;i<arr.length; i++){
        System.out.print(arr[i]+" ");
       }
    }
    
}
