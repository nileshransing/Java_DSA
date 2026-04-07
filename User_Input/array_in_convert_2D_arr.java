package Java_DSA.User_Input;

import java.util.Scanner;

public class array_in_convert_2D_arr {

    public static void main(String[] args) {
        
        Scanner sc= new Scanner(System.in);

        int row= 2, col=3;
        int [][]arr=new int[row][col];

        System.out.println("Enter array");

       // String input= sc.nextLine();
      //  String value[] = input.split("\\s+");

       // int k=0;
        for(int i=0;i<row ; i++){
            for(int j=0;j<col; j++){
                arr[i][j] =sc.nextInt();
              //  arr[i][j] = Integer.parseInt(value[k]);
             //   k++;
            }
        }
        
        // print matrix
         for(int i=0;i<row ; i++){
            for(int j=0;j<col; j++){
              System.out.print(arr[i][j]+" ");
            }
            System.out.println();
        }
        
    }
    
}
