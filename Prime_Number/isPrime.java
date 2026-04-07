package Java_DSA.Prime_Number;

import java.util.Scanner;

public class isPrime {

    public static void main(String[] args) {
        
    // user Input
    Scanner sc=new Scanner(System.in);
    System.out.println("Enter numner ");
    int num =sc.nextInt();

    boolean isprime =true;

    if(num<=1){
        System.out.println("Not Prime");
        return;
    }

    for(int i=2;i<num;i++){
    if(num % i == 0){
       isprime= false;
        break;
    }

    }
    if(isprime){
        System.out.println(" prime");
    }else{
        System.out.println("Not Prime");
    }

    }
}