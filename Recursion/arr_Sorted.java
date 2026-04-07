package Java_DSA.Recursion;

public class arr_Sorted {

    public static boolean issorted(int arr[], int idx){

        if(idx ==arr.length-1){
            return true;
        }

        if(arr[idx] <= arr[idx+1]){

             return issorted(arr, idx+1);
        }
        else{
            return false;
        }
       
       
    }

    public static void main(String[] args) {
        System.out.println();
        int arr[] ={1,1,0};

        if(issorted(arr, 0)){
            System.out.println("Sorted");
        }else{
            System.out.println("Not Sorted");
        }
       

    }
    
}
