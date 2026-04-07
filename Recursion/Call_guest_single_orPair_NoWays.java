package Java_DSA.Recursion;

public class Call_guest_single_orPair_NoWays {

    public static int callGuest(int n){

        // base case
        if(n <=1){
            return 1;
        }

        int single= callGuest(n-1);

        int pair = (n-1)*callGuest(n-2);

        return single + pair;

    }

    public static void main (String args[]){

        // guest
        System.out.println();
        int n=4;
        System.out.println(callGuest(n));


    }
    
}
