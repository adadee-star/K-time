import java.util.Scanner;

public class Ktime {
    public static void main(String[] args) {
        Scanner scn = new Scanner(System.in);
        System.out.print("Enter the number of intergers in the array: ");
        int n = scn.nextInt();
        int[] a = new int[n];
        System.out.println("Enter the intergers of the array:");
        for (int i = 0; i < n; i++) {
            a[i] = scn.nextInt();
        }
        System.out.println("Maximum sum is: " + maxSubArraySum(a));
        scn.close();
    }
    static int maxSubArraySum(int a[]){
        int size = a.length;
        int max_so_far = Integer.MIN_VALUE, max_ending_here = 0;
        for (int i = 0; i < size; i++) {
            max_ending_here = max_ending_here + a[i];
            if (max_so_far < max_ending_here)
                max_so_far = max_ending_here;
            if (max_ending_here < 0)
                max_ending_here = 0;
        }
        return max_so_far;
    } 
}