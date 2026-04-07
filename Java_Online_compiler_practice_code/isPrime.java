package Java_DSA.Java_Online_compiler_practice_code;

public class isPrime {
    
    public static void main(String args[]){
        
        int n=14;
        boolean isprime=true;
        if(n<2){
           isprime= false;
            
        }else if(n==2){
              isprime = true;
        }else{
            
            for(int i=2;i<n;i++){
                if(n % i == 0){
                isprime=false;
                break;
                }
            }
        }
       String result= isprime ? "prime": "Not prime"; 
       
       System.out.println("The number " +n+ " is "+result);
    }

    
}
