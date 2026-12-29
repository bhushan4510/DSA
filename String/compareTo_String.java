package String;

public class compareTo_String {
public static int compareTo(String a, String b ){

  int len = Math.min(a.length(),b.length());
    for (int i = 0; i < len; i++) {
        if (a.charAt(i)!=b.charAt(i)){
            return a.charAt(i)-b.charAt(i);
        }
    }

return a.length()-b.length();
}
    public static void main(String[] args) {
        String a="bhushan";
        String b = "bhus";
        System.out.println(a.compareTo(b));

        System.out.println(compareTo(a,b));
    }
}
