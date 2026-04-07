package Java_DSA.Prime_Number;

public class find_sum_prime_number {
    public static boolean isprime(int n){

        if(n<=1){
            return false;
        }
        for(int i=2;i<n;i++){
            if(n % i ==0){
                return false;
            }
        }
            return true;

    }
    public static void main(String args[]){
            int sum=0;

        for(int i=1;i<=50;i++){
            if(isprime(i)){
            System.out.print(i+" ");

            sum +=i;
            }
        }
          System.out.println(" sum is "+sum);
       
    }
    
}
