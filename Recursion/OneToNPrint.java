package Recursion;

import java.util.Scanner;


public class OneToNPrint {
    static int n;
    public static void main(String[] args) {
        Scanner in=new Scanner(System.in);
        System.out.print("Enter a number :");
       int  n=in.nextInt();
       print(n);


    }

    public static void print(int n) { // change sequence of statement , call back print last first
        if(n==0) return;
        print(n-1);
        System.out.println(n);
    }

//    public static void print(int x) {   print(1);   M2 Global variable
//
//        if(x>n) return;
//        System.out.println(x);
//        print(x+1);
//    }

//   public static void print(int n, int x) {  print(n,1) Two variable
//
//        if(n<x) return;
//        System.out.println(x++);
//
//        print(n,x++);
//    }
}
