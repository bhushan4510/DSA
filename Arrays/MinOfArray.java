package Arrays;

import java.util.Scanner;

public class MinOfArray {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a size of array: ");
        int n= in.nextInt();
        int[] arr= new int[n];

        System.out.println("Enter the element of array:");
        for (int i = 0; i < n; i++) {
            System.out.print("arr"+(i+1)+": ");
            arr[i]= in.nextInt();
        }

        int min= Integer.MAX_VALUE;//arr[0];

        for (int i = 0; i < n; i++) {
            if (arr[i]<min)
                min=arr[i];

        }
        System.out.println("Minimum number of array : "+min);

    }
}
