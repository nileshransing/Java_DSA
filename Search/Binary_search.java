package Java_DSA.Search;

public class Binary_search {

    public static boolean binarySearch(int arr[], int low, int high, int key) {

        // Base condition
        if (low > high) {
            return false ;  // Not found
        }

        int mid = low + (high - low) / 2;

        if (arr[mid] == key) {
            return true;  // Found
        }
        else if (arr[mid] < key) {
            return binarySearch(arr, mid + 1, high, key); // Search right
        }
        else {
            return binarySearch(arr, low, mid - 1, key); // Search left
        }
    }

    public static void main(String[] args) {

        int arr[] = {2,4,6,8,10,12,14};
        int key = 10;

        boolean result = binarySearch(arr, 0, arr.length - 1, key);

        if(result )
            System.out.println("Element found");
        else
            System.out.println("Element not found");
    }
}