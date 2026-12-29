package Arrays;

import java.util.Scanner;

public class negativeNumber {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a size of array :");
        int n=in.nextInt();
        int[] arr = new int[n];

        System.out.println("Enter the element of array:");
        for (int i = 0; i < n; i++) {
            arr[i]=in.nextInt();
        }

        for (int i = 0; i < arr.length; i++) {
               if (arr[i]<0) System.out.println(arr[i]);
        }
    }
}
