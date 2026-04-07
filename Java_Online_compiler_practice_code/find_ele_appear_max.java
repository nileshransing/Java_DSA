package Java_DSA.Java_Online_compiler_practice_code;

 import java.util.*;
public class find_ele_appear_max {

    public static void maxfreqelement(int num[],int n){
        
        HashMap<Integer, Integer> map= new HashMap<>();
        for(int i=0;i<num.length;i++){
            
            if(map.containsKey(num[i])){
                map.put(num[i],map.get(num[i])+1);
            }else{
                map.put(num[i],1);
            }
        }
        // print frequenct
        for(int key: map.keySet()){
            if(map.get(key) > n/3 ){
                System.out.println(key);
            }
        }
        
    }
    
    public static void main(String []args){
        
        int num[] = {2,4,5,1,5,7,1,1,1};
        int n=9;
        
        maxfreqelement(num,n);
    }

    
}
