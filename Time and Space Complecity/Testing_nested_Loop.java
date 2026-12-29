import java.util.Scanner;

public class Testing_nested_Loop {

    public static void main(String[] args) {

        Scanner in = new Scanner(System.in);
        int n= in.nextInt();
        int a=5,b=10;
        System.out.println(a +"  "+b);

        a=(a+b)-(b=a);
        System.out.println(a +"  "+b);

        a=a+b;//5+10=15
        b=a-b;//15-10=5
        a=a-b;//15-5=10

//        for (int i = 0; i < n; i++) {
//            for (int j = i+1; j < n; j++) {
//                System.out.print(j);
//            }
//            System.out.println();
//        }
    }
}
