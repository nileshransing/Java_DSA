package Java_DSA.Array;

public class Segragate_0_and_1 {

    public static void main(String[] args) {
        
        int arr[] ={1,0,1,0,1,1,0};

        int zeros=0;
        int ones=0;
        
        for(int a:arr){
            if(a==1) {
                ones++;
            }else if(a==0){
                zeros++;
            }
        }    

        for(int i=0;i<zeros;i++){

            arr[i]=0;
        }
        for(int i=zeros;i<arr.length;i++){

            arr[i]=1;
        }
        System.out.println("Segragated elements are: ");
        for(int e:arr){
            System.out.print(e+" ");
        }
    }
    
}
