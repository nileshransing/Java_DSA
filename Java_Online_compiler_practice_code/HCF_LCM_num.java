package Java_DSA.Java_Online_compiler_practice_code;

public class HCF_LCM_num {
     public static void main(String args[]){
         
        //  find HCF/GCD(Greatest common divisor)
        int a=24;
        int b=18;
        int gcd=0;
        long lcm=0;
        for(int i=2;i<=Math.min(a,b);i++){
            if(a % i==0 && b % i==0 ){
                
                gcd =i;

                lcm=(a*b)/gcd; // LCM
            }
        }
        System.out.println("HCF "+gcd);
         System.out.println("LCM "+lcm);
    }
    
}
