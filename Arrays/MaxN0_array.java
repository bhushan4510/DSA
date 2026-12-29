package Arrays;

import com.sun.jdi.IntegerValue;

import java.util.Scanner;

public class MaxN0_array {

    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a size of array: ");
        int n= in.nextInt();
        int[] arr= new int[n];

        System.out.println("Enter the element of array");
        for (int i = 0; i<n; i++ ){
            System.out.print("arr"+(i+1)+": ");
            arr[i]=in.nextInt();
        }

        int max = Integer.MIN_VALUE;//arr[0];
        for (int i = 0; i < n; i++) {
           if (arr[i]>max)
               max=arr[i];

        }
        System.out.println("Maximum number from your array : "+max);

    }
}
