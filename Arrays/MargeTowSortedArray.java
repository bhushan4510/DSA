package Arrays;

public class MargeTowSortedArray {

    public static void main(String[] args) {
        int[] a = {3,4,6,7,9,55};
        int[] b = {1,2,5,8,45,83};
        int[] c = new int[a.length+b.length];
        for (int x:c){
            System.out.print(x+" ");
        }
        System.out.println();
        System.out.println("after marge");
        marge(a,b,c);
        for (int x:c){
            System.out.print(x+" ");
        }


    }

  public static void marge(int[] a, int[] b, int[] c) {

        int i=0,j=0,k=0;

        while(i<a.length && j<b.length){
//             if (a[i]<b[j])  c[k++]=a[i++];
//               else c[k++]=b[j++];
               c[k++]=a[i]<b[j]?a[i++]:b[j++];        // tarnary oprator
        }

        while (i<a.length) c[k++]=a[i++];
        while (j<b.length) c[k++]=b[j++];

    }

}
