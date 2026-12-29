import java.util.Scanner;

public class NumberSpiral {
    public static void main(String[] args) {
        Scanner in =new Scanner(System.in);
        System.out.println(" Enter a number : ");
        int n=in.nextInt();

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <=n ; j++) {
//                if(i>j){
//                    System.out.print(j);
//                } else{
//                    System.out.print(i);
//                }
                System.out.print(Math.min(i,j)+" ");
            }
            System.out.println();
        }
        
    }
}
