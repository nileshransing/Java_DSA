package Java_DSA.String_problems;

    public class Remove_duplicate_str {

    public static boolean map[] = new boolean[26];

    // recusion mtd
    public static void removeDuplicate(String str, int idx,String newString){
         // base condiotn
            if(idx==str.length()){
                System.out.println(newString);
                return;
            }

        char currchar= str.charAt(idx);
        if(map[ currchar - 'a'] ==true){
            removeDuplicate(str, idx+1, newString);
        }else{
            newString +=currchar;
            map[currchar - 'a'] = true;
            removeDuplicate(str, idx+1, newString);
        }

    }
    public static void main (String args[]){

        System.out.println();
        String str ="abbccda";

        removeDuplicate(str, 0, "");

    }    
}
