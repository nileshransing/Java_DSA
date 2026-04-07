package Java_DSA.pattern;

public class Butterfy {

    public static void main(String[] args) {
        
        System.out.println("Butterfly pattern");
        int n=4;
        for(int i=1; i<=n; i++){

            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");

            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            System.out.println();
        }

        // second part reverse of loop

          for(int i=n; i>=1; i--){

            for(int j=1;j<=i;j++){
                System.out.print("*");
            }
            for(int j=1;j<=2*(n-i);j++){
                System.out.print(" ");

            }
            for(int j=1;j<=i;j++){
                System.out.print("*");
            }

            System.out.println();
        }

        
    }
    
}
