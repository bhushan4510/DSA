import java.util.Scanner;

public class HWq_NO_name {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.print("Enter a number:");
int n = in.nextInt();
int a = n;
        for (int i = 1; i <=n ; i++) {

            for (int j = 1; j <i ; j++) {
                System.out.print("  ");
            }
            for (int j = 1; j <=n+1-i ; j++) {
                System.out.print("* ");
            }

            System.out.println();

        }

    }
}
