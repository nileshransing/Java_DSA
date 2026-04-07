package Java_DSA.Matrix_problem;

 import java.util.*;

public class Diagonal_Sum {
    
    public static void main(String args[]){
        
        Scanner sc= new Scanner(System.in);
        
        int n=3;
        int m=3;
        System.out.println("Enter element");
        
        int arr[][] = new int[n][m];
        
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = sc.nextInt();
            }
          
        }
        // print matrix 
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
               System.out.print(arr[i][j]+" ");
            }
              System.out.println();
        }
        int sum=0;
        int a=arr.length;
         for(int i=0;i<a;i++){
            
              sum +=arr[i][i]; // primary diagonal
              
              if(i != a-i-1){
                   sum +=arr[i][a-i-1]; // secondary diagonal
              }
        }
        
        System.out.println(sum);
    }
}
    

