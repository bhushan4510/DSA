import java.util.Scanner;

public class StarPlus {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a odd number: ");
        int n = in.nextInt();
int mid = (n+1)/2;
        for (int i = 1; i <=n ; i++) {
            for (int j = 1; j <=n ; j++) {
                if (mid==i || mid==j) {
                    System.out.print(" *");
                }else {
                    System.out.print("  ");
                }
            }
            System.out.println();
        }

    }
}
//                      *        only for odd number:
//                      *
//                      *
//                * * * * * * *
//                      *
//                      *
//                      *