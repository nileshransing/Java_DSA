package Java_DSA.pattern;

public class Half_pyramid_number {

    public static void main(String[] args){

        int n=5;
        System.out.println();
        for(int i=1;i<=n; i++){

            for(int j=1; j<=i;j++){
                System.out.print(j);
            }
            System.out.println();

        }

        // Inverted 

        //   for(int i=n;i>=1; i--){

        //     for(int j=1; j<=i;j++){
        //         System.out.print(j+" ");
        //     }
        //     System.out.println();

        // }


    }
    
}
