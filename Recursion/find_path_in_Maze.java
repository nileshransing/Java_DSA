package Java_DSA.Recursion;

public class find_path_in_Maze {

    public static int countPath(int i, int j, int n, int m){

        // base condition
        if(i == n || j==m){
            return 0;
        }
        if(i==n-1 && j==m-1){
            return 1;
        }

        // move downwards
        int downwards= countPath(i+1, j, n, m);

        // move right
        int rightwards = countPath(i, j+1, n, m);

        return downwards + rightwards;
    }
    public static void main(String[] args) {
        System.out.println();
        int n=3,m=3;
        int totalpaths= countPath(0, 0, n, m);
        System.out.println("Total paths are: "+totalpaths);


    }
    
}
