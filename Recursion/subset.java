package Recursion;
import java.util.*;

public class subset {
    public static void main(String[] args) {
        String s="abc";
        List<String> list=new ArrayList<String>();
        printsubset("", s, 0 ,list);
        System.out.print(list);
    }

    private static void printsubset(String ans, String s, int idx,List<String> list) {
      if(idx==s.length()){
        list.add(ans);
          return;
      }

        char ch=s.charAt(idx);

        printsubset(ans+ch,s,idx+1,list);
        printsubset(ans, s,idx+1,list);
    }
}
