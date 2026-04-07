package Java_DSA.Recursion;

public class Place_tiles_onFloor_inWays {

    public static int placeTiles(int n,int m){

        if(n==m){
            return 2;
        }
        if(n<m){
            return 1;
        }

        // vertically
        int vertically = placeTiles(n-m, m);

        // horizontally
        int horizontally = placeTiles( n-1, m);

        return vertically + horizontally;
    }

    public static void main(String[] args) {
        System.out.println();
        int n=10, m=2;
        System.out.println(placeTiles(n, m));

    }
    
}
