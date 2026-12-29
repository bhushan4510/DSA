import java.util.Scanner;

public class Diamond {


        public static void main(String[] args) {
            Scanner in= new Scanner(System.in);
            System.out.println("Enter a number :");
            int n = in.nextInt();
            int a = n-1; // number of blank space
            int b = 1;  // number of star
            for (int i = 1; i <=n ; i++) {

                for (int j = 1; j <=a; j++) {
                    System.out.print("  ");
                }
                for (int j = 1; j<= b;  j++) {

                    System.out.print("* ");
                }
                a--;
                b+=2;

                System.out.println();
            }

            int c=1;
            int d=2*n-3;
            for (int i = 1; i <= n-1; i++) {
                for (int j = 1; j <= c; j++) {
                    System.out.print("  ");
                }
                for (int j = 1; j <=d; j++) {
                    System.out.print("* ");
                }
                c++;
                d=d-2;
                System.out.println();

            }



            }
        }




