package Method;

import java.util.Scanner;

public class permutation {

    public static int nFact(int n){
        int nFact =1;
        for (int i = 1; i <=n; i++) {
            nFact = nFact*i;
        }
        return nFact;

    }
    public static int rFact(int r){
        int rFact =1;
        for (int i = 1; i <=r ; i++) {
            rFact=rFact*i;
        }
        return rFact;
    }
    public static int nr(int n , int r){
        int t=r-n;
        nFact(t);
        return t;
    }

    public static int permutation(int n,int r,int t){
        int ni = nFact(n);
        int ri =rFact(r);
        int p = ni/(ri*t);
        return p;

    }


    public static void main(String[] args) {
        Scanner in = new Scanner(System.in);

        System.out.println("Enter a n :");
        int n=in.nextInt();

        System.out.println("Enter a r:");
        int r=in.nextInt();

        int ni=nFact(n);
        int ri =rFact(r);
        int ti=nr(ni,ri);
        System.out.println(" permutation "+ permutation(ni,ri,ti));

    }
}
