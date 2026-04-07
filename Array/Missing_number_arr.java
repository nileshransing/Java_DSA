package Java_DSA.Array;

public class Missing_number_arr {
    public static void main(String[] args) {
        // assume n natural numbers
        int arr[]={3,4,5,6,7,1};
        int n=arr.length+1;

        int natural_num_sum=n*(n+1)/2;
        int arr_sum=0;

        for(int i=0;i<arr.length;i++){
            arr_sum +=arr[i];
        }
        System.out.print("Missing Number is: ");
        System.out.println(natural_num_sum- arr_sum);
    }
    
}
