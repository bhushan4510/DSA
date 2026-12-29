import java.util.Scanner;

public class Star_Cross {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);
        System.out.println("Enter a odd number:");
        int n = in.nextInt();


        for (int i = 1; i<=n ; i++) {
            for (int j = 1; j<=n ; j++) {

                if(i==j || (i+j)==n+1){
                    System.out.print("* ");
                }else {
                    System.out.print("  ");
                }


        }
            System.out.println();
    }
}
}

//                         *           *      only for odd number
//                           *       *
//                             *   *
//                               *
//                             *   *
//                           *       *
//                         *            *