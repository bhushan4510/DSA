package Method;

import java.util.Scanner;

public class MaxOfThree {
    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        System.out.print("Enter four number :");
        int a = in.nextInt();
        int b = in.nextInt();
        int c = in.nextInt();
        int d = in.nextInt();

//System.out.println(Math.max(Math.max(a,b),c));
        System.out.println(Math.max(Math.max(Math.max(a,b),c),d));
    }
}
