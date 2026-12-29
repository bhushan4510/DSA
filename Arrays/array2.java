package Arrays;

import java.util.Scanner;

public class array2 {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        int[] arr = new int[7];

        System.out.println("Enter array elements");

        // intialize array form user
        for (int i = 0; i < 7; i++) {
            arr[i]=in.nextInt();

        }
            // printing double of array elements
        for (int i = 0; i < 7; i++) {
            System.out.print(2*arr[i]+"  ");
        }

        // printing original array
        for (int i = 0; i < 7; i++) {
            System.out.print(arr[i]+" ");
        }


    }
}
