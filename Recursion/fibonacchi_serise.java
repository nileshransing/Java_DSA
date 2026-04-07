package Java_DSA.Recursion;

public class fibonacchi_serise {

    public static void printfib(int a, int b, int n){

        if(n==0){    // Base condition
            return;
        }

        int c = a + b;   // fib series addtion of last two Number
        System.out.print(c+" ");

        printfib(b, c, n-1); //calling function

    }

    public static void main(String[] args) {
        System.out.println("Fibonacchi series is: ");

        int a=0, b=1;
        
        System.out.print(a+" ");
        System.out.print(b+" ");

        int n=8;

        printfib(a, b, n-2);


    }
    
}
