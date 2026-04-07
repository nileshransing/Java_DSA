package Java_DSA.Array;

public class Wave_arr {
    public static void main(String[] args) {

        int arr[]={3,5,1,7,4,6,9,12};

        for(int i=0; i<arr.length-1;i+=2){
            int temp= arr[i];

            arr[i]=arr[i+1];

            arr[i+1] =temp;

        }

        for(int a:arr){
            System.out.print(a+" ");
        }
    }
    
}
