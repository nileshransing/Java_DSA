package Java_DSA.Array;

public class move_zero_end_arr {

    public static void main(String[] args) {
        
        int arr[]={5,0,3,2,0,4,0};

        int j=0;

        for(int i=0;i<arr.length;i++){

            if(arr[i] != 0){
                int temp= arr[i];
                arr[i] = arr[j];
                arr[j] =  temp;
                j++;
            }
        }

        for(int e:arr){
            System.out.print(e+" ");
        }
    }
    
}
