package Recursion;

import java.util.Scanner;

public class aPowb {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter base number:");
        int n1=in.nextInt();
        System.out.print("Enter Exponent number:");
        int n2=in.nextInt();
        System.out.println(n1+" raised to power "+n2+" = "+pow(n1,n2));



    }

    private static int pow(int a, int b) {
        if(b==0) return 1;
        int call=pow(a,b/2);

        if(b%2==0) return call*call;
        else return a*call*call;
    }

//    private static int pow(int a, int b) {
//        if(b==0) return 1;
//
//        return a*pow(a,b-1);
//
//    }
}
