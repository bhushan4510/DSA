package String;

import java.util.Scanner;

public class Number_Of_Vowels {
    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        String s = in.nextLine();
        int vowels = 0;
//        for (int i = 0; i < s.length(); i++) {
//               char ch = s.charAt(i);
//            if (s.charAt(i)=='a' || s.charAt(i)=='e'|| s.charAt(i)=='i'|| s.charAt(i)=='o'||s.charAt(i)=='u' ) {
//                vowels++;
//            }
//        }
        for (int i = 0; i < s.length(); i++) {
               char ch = s.charAt(i);
            switch (ch) {

                case 'a':
                case 'e':
                case 'i':
                case 'o':
                case 'u':
                    vowels++;
                    break;

            }

        }

        System.out.println("Number of vowels =" + vowels);
    }
}
