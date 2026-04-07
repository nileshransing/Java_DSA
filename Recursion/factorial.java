package Java_DSA.Recursion;

public class factorial {

    public static int calfactorial(int n){
        if(n==1 || n==0){
            return 1;
        }

        // int fact= calfactorial(n-1);
        // return n * fact;
        return n*calfactorial(n-1);
    }

    public static void main(String[] args) {
        int n=3;
        
      int ans = calfactorial(n);

      System.out.println(" factorial is: "+ ans);

    }
    
}
