package Recursion;

public class GCD {
    public static void main(String[] args) {
        int n=9,m= 27;
        int gcd=0;

     for(int i=1; i<=n && i <=m; i++) {
         if(n%i==0 && m%i==0) gcd=i;

     }
        System.out.println(gcd);
        System.out.println(reGCD(n,m));

    }

    private static int  reGCD(int a, int b) {
     if(b==0) return a;
     return reGCD(a,b%a);
    }

}
