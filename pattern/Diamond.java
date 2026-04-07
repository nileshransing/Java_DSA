package Java_DSA.pattern;

public class Diamond {

    public static void main(String[] args) {
        
        int n=4;
        System.out.println("diamond Pattern");
        for(int i=1;i<=n;i++){
            
            // space
            for(int j=1; j<=n-i;j++){
                System.out.print(" ");
            }

            // print *
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }

        // rever for loop to make pyramid to diamond

        for(int i=n;i>=1;i--){
            
            // space
            for(int j=1; j<=n-i;j++){
                System.out.print(" ");
            }

            // print *
            for(int j=1;j<=2*i-1;j++){
                System.out.print("*");
            }
            System.out.println();
        }
    }
    
}
