import java.util.Scanner;

public class pyramid_M2_without_math {

    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        System.out.println("Enter a number :");
        int n = in.nextInt();
        int a = n-1; // number of blank space
        int b = 1;  // number of star 
        for (int i = 1; i <=n ; i++) {

            for (int j = 1; j <=a; j++) {
                System.out.print("@ ");
            }
            for (int j = 1; j<= b;  j++) {

                System.out.print("* ");
            }
            a--;
            b+=2;

            System.out.println();
        }
    }

}
