package Arrays;

import java.util.Scanner;

public class Search_in_array {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a number you want to search: ");
        int x=in.nextInt();
        boolean flag=false;

        int[] nums = {14,74,75,78,75,89,965,567,53,5666,6542,};
        for (int i = 0; i < nums.length; i++) {
            if (nums[i]==x) {flag=true; break;}
        }
        if (flag) System.out.println("your number is present in given array");
        else System.out.print("number is not found ");

    }
}
