package Java_DSA.Array;

public class reverse_arr_form_any_index {

    public static void main(String[] args) {
        
        int arr[]= {3,5,  2,7,9,4,  44};

        // reverse only intex 2 to 5

        int i=2;
        int j=5;

        while (i<j) {
            int temp = arr[i];
            arr[i] = arr[j];
            arr[j] = temp;
            i++;
            j--;
        }

        for(int e : arr){
            System.out.print(e+" ");
        }
    }
    
}
