package Java_DSA.pattern;

public class triangle_0_1 {
    public static void main(String[] args) {
        
        int n=5;
System.out.println("0 and 1 pattern");
        for(int i=1; i<=n; i++){

            // for(int j=1;j<=n-i;j++){    // for pyramid take spaces
            //     System.out.print(" ");
            // }

            for(int j=1;j<=i;j++){

                if((i+j) % 2==0){
                    System.out.print(1);
                }else{
                    System.out.print(0);
                }

            }
            System.out.println();
        }
    }
    
}
