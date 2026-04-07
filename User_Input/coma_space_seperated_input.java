package Java_DSA.User_Input;

import java.util.ArrayList;
import java.util.Scanner;

public class coma_space_seperated_input {

    public static void main(String args[]){

        Scanner sc=new Scanner(System.in);

        String input= sc.nextLine();

        String str[]= input.split(",");

   
    int arr[] =new int[str.length];
      for(int i=0;i<str.length;i++){
          arr[i] =  Integer.parseInt(str[i]);
          
      }

      for(int n:arr){
        System.out.println(n+" ");
      }
      sc.close();
    }
    
}
