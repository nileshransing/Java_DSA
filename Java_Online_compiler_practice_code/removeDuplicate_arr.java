package Java_DSA.Java_Online_compiler_practice_code;




import java.util.*;
public class removeDuplicate_arr{

    public static void main(String args[]){
        
        // user input
    //     System.out.println("Enter array");
    //     Scanner sc= new Scanner(System.in);
        
    //     String input=sc.nextLine();
    //     String arr[]= input.split("\\s+");
        
    //   // ArrayList<Integer> list= new ArrayList<>();
        
    //     int num[] = new int[arr.length];
    //     // convert to int array
    //     for(int i=0;i<arr.length;i++){
    //      num[i]= Integer.parseInt(arr[i]);
            
    //     }
    //   /// print array
    //     for(int n: num ){
    //         System.out.print(n+" ");
    //     }
        
    //     // remove duplicate 
    //     Arrays.sort(num); // first sort array
    //     int j=0;
        
    //     for(int i=0; i<num.length-1;i++){
    //         if(num[i] != num[i+1]){
    //             num[j] =num[i];
    //             j++;
    //         }
    //     }
    //      num[j]=num[num.length-1];

    //      System.out.println("Unique array ");
    //     for(int i=0;i<=j;i++){
    //          System.out.print(num[i]+" ");
    //     }
        
        
        // using hashset
        
        int arr[] ={3,5,7,432,2,4,7,3,2};
        
        HashSet<Integer> set= new HashSet<>();
        
        for(int e:arr){
            set.add(e);
    
        }
         System.out.print(set);
    }
}
    

