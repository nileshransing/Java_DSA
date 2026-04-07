package Java_DSA.Java_Online_compiler_practice_code;

public class Second_max {

    
    public static void main(String args[]){
        
        int arr[] = {4,6,12};
        
        int max=Integer.MIN_VALUE;
        int second=Integer.MIN_VALUE;
        
        for(int i=0;i<arr.length;i++){
            if(arr[i]>max){
                
               second=max;
                max=arr[i];

            }else if(arr[i]>second && arr[i] != max){
                second = arr[i];
            }
        }
        System.out.println("Second Max is "+second);
        
        // int Max=-1;
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i]>Max){
        //         Max=arr[i];
        //     }
        // }
        //   System.out.println("Max is "+Max);
    }

    
}
