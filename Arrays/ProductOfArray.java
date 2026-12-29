package Arrays;

import java.util.Scanner;

public class ProductOfArray {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a size of array: ");
        int n= in.nextInt();
        int[] arr= new int[n];
        int product =1;
        System.out.println("Enter the element of array");
        for (int i = 0; i<n; i++ ){
            System.out.print("arr"+i+1+": ");
            arr[i]=in.nextInt();
        }
        for (int i = 0; i < n; i++) {
            product*=arr[i];

        }
        System.out.println("product of your array : "+product);

    }
}
