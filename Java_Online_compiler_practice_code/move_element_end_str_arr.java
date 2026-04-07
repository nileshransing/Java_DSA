package Java_DSA.Java_Online_compiler_practice_code;

public class move_element_end_str_arr {
    
    public static void movecharr(String str, String newstr,int count, int idx){
        
        if(idx==str.length()){
            for(int i=1;i<=count;i++){
                newstr +='a';
            }
            System.out.println(newstr);
            return;
        }
        
        char currchar=str.charAt(idx);
        if(currchar == 'a'){
            count++;
            movecharr(str, newstr,count,idx+1);
        }else{
            newstr+=currchar;
            movecharr(str, newstr,count,idx+1);
        }
    }
    
    public static void main(String args[]){
        // Move char end of stirng using recursion
        String str= "abadc";
        char ch='a';
      int count=0;
        String newstr;
        movecharr(str,"",0,0);
        
         // Move char end of stirng using loop
        // String str="abca";
        // char move='a';
        // String newString= "";
        // int count =0;
        // for(int i=0;i<str.length();i++){
        //     char currchar= str.charAt(i);
            
        //     if(currchar !=move ){
        //         newString +=currchar;
        //     }else{
        //         count++;
        //     }
        // }
        // System.out.println(newString);
        
        // for(int i=1; i<=count;i++){
        //     newString +=move;
        // }
        
        //   System.out.println(newString);
        
        
        // move 0 to end of array
        // int arr[]={3,0,6,0,9,2,0};
        
        // int j=0;
        
        // for(int i=0;i<arr.length;i++){
        //     if(arr[i] != 0){
        //         int temp= arr[i];
        //         arr[i] = arr[j];
        //         arr[j] = temp;
        //         j++;
        //     }
            
           
        // }
        //  for(int a:arr){
        //         System.out.print(a+" ");
        //     }
    }
}

