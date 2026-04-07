package Java_DSA.Recursion;

public class Move_x_endof_String {

    public static void moveall(String str, int idx, int count, String newString){

        // base condition
        if(idx== str.length()){

            for(int i=0;i<count;i++){
                newString +='x';
            }

            System.out.println(newString);
            return;
        }

        // main condition
        char currchar = str.charAt(idx);
        if(currchar == 'x'){
            count++;
            moveall(str, idx+1, count, newString);
        }else{
            newString +=currchar;
            moveall(str, idx+1, count, newString);
        }

    }
    public static void main(String[] args) {
        
        String str = "abxvdxxd";
      System.out.println();
        moveall(str, 0, 0, "");
    }
    
}
