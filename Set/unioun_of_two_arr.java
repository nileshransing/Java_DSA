
 package Java_DSA.Set;

import java.util.HashSet;

class unioun_of_two_arr {

    public static void uniounofarr(int arr1[], int arr2[] ){

        HashSet<Integer> set= new HashSet<>();
        for(int i=0; i<arr1.length;i++){
            set.add(arr1[i]);
        }
         for(int i=0; i<arr2.length;i++){
            set.add(arr2[i]);
        }
        System.out.println(set);
        System.out.println("Size of Unioun is "+set.size());

    }
    public static void main(String[] args) {
        
        int arr1[] ={7,3,9};
        int arr2[] = {6,3,9,3,2,5};

        System.out.println();
        uniounofarr(arr1, arr2);
    }
    
}