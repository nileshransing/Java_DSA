package Java_DSA.Matrix_problem;

 import java.util.*;

public class Row_column_max_sum {
    
    public static void main(String args[]){
        
        Scanner Sc=new Scanner(System.in);
     
        int n=2,m=3;
        
        int maxsum=0;
        System.out.println("Enter a element");
        String input= Sc.nextLine();
        String str[] = input.split("\\s+");
        
        
        int arr[][] = new int[n][m];
        int k=0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                arr[i][j] = Integer.parseInt(str[k]);
                k++;
            }
        }
        // print element
         for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                System.out.print(arr[i][j]+" ");
            }
             System.out.println();
        }
        
         // sum of row element
         int rowNumber = -1;
         for(int i=0;i<n;i++){
            int sum=0;
             
            for(int j=0;j<m;j++){
                 
               sum +=arr[i][j];
               
               // max sum of column element
               // sum +=arr[j][i];
                //  if(sum > maxsum){
                // maxsum = sum;
                // rowNumber = i;
            }
               if(sum > maxsum){
                maxsum = sum;
                rowNumber = i;
            }
        }
        
         System.out.println("max sum is "+maxsum);
          System.out.println(rowNumber);
        
    }

    
}
