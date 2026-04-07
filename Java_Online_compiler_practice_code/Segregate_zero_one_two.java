package Java_DSA.Java_Online_compiler_practice_code;

  import java.util.*;
public class Segregate_zero_one_two {
    
    public static void main(String args[]){
        
        Scanner sc= new Scanner(System.in);
        System.out.println("Enter size of array");
        int n=sc.nextInt();
        
        System.out.println("Enter array");
        int arr[] =new int[n];
        
        for(int i=0;i<arr.length;i++){
            arr[i] = sc.nextInt();
        }
        int zero=0;
        int one =0;
        int two =0;

        for(int a:arr){
            if(a==0){
                zero++;
            }else if(a==1){
                one++;
            }else{
                two++;
            }
        }
        // add zero first
        for(int i=0;i<zero;i++){
            arr[i]= 0;
        }
        // Add one 
        for(int i=zero;i<(zero+one);i++){
            arr[i]=1;
        }
        // then add two (2)
         for(int i=(zero+one);i<arr.length;i++){
            arr[i]=2;
        }
        
        for(int s:arr){
            System.out.print(s+" ");
        }
    }

    
}
