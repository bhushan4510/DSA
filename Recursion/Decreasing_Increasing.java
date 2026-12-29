package Recursion;

import java.util.Scanner;

public class Decreasing_Increasing {
    public static void main(String[] args) {

        Scanner in =new Scanner(System.in);
        System.out.print("Enter a number:");
        int n=in.nextInt();
        di(n);
    }

   public static void di(int n) {

        if(n==1){
            System.out.print(n+" ");
            return;}
       System.out.print(n+" ");
        di(n-1);
      // if(n!=1)
           System.out.print(n+" ");
    }
}
