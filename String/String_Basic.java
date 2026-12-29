package String;

import java.util.Scanner;

public class String_Basic {
    public static void main(String[] args) {
        char[] str = {'b', 'h', 'u', 's', 'h', 'a', 'n'};
        for (char x : str) {
            System.out.print(x + " ");
        }
        Scanner in = new Scanner(System.in);
        String str3 = in.next();
        System.out.println(str3);

        String str2 = in.nextLine();
        System.out.println(str2);


    }
}
