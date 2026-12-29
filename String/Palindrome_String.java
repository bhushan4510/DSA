package String;

import java.util.Scanner;

public class Palindrome_String {
    public static void main(String[] args) {
        Scanner in= new Scanner(System.in);
        String s=in.nextLine();
        boolean flag =true;
        int i=0;
        int j=s.length()-1;

      while (i<j){

            if(s.charAt(i)!=s.charAt(j)){
                flag =false;
                break;
            }
            i++;
            j--;
        }
        if(flag){
            System.out.println("String is Palindrome ");
        }else{

            System.out.println("NOT palindrome");
        }

    }
}
