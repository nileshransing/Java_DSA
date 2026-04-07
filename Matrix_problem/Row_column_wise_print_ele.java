package Java_DSA.Matrix_problem;

    import java.util.*;
    
public class Row_column_wise_print_ele {

    public static void main(String[] args) {

       Scanner sc=new Scanner(System.in);
       System.out.println("Enter row length");
       int row= sc.nextInt();
        System.out.println("Enter column length");
       int column= sc.nextInt();

        System.out.println("Enter Array element ");
        int arr[][] =new int[row][column];
        int n = arr.length;
        
        // take user input
        for(int i=0;i<row;i++){
            for(int j=0; j<column;j++){
                arr[i][j]=sc.nextInt();
            }
           
        }
        // print matrix
          for(int i=0;i<row ; i++){
            for(int j=0;j<column; j++){
              System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }

        // Row-wise print matrix
        System.out.println("Row-wise:");
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(arr[i][j] + " ");
            }
            System.out.println();
        }

        // Column-wise print matrix
        System.out.println("Column-wise:");
        for(int i = 0; i < n; i++){
            for(int j = 0; j < n; j++){
                System.out.print(arr[j][i] + " ");
            }
            System.out.println();
        }
    }

    
}
