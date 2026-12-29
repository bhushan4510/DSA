import java.util.Scanner;

public class Odd_number_triangle {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = in.nextInt();

        for (int i = 1; i <=n ; i++) {
            int a=1;
            for (int j = 1; j <=i ; j++) {
                System.out.print(a+" ");
                a=a+2;
            }
            System.out.println();
        }
    }
}
