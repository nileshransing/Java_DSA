package Java_DSA.Java_Online_compiler_practice_code;


    import java.util.*;

public class Palindrome_in_Range_num {
    
    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);
        System.out.println("Enter range:");

        int start = sc.nextInt();
        int end = sc.nextInt();

        for (int i = start; i <= end; i++) {

            int num = i;
            int temp = num;
            int reverse = 0;

            while (num > 0) {
                int r = num % 10;
                reverse = reverse * 10 + r;
                num = num/10;
            }

            if (temp == reverse) {
                System.out.print(temp + " ");
            }
        }

        sc.close();
    }

    
}
